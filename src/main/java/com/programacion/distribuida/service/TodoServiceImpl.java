package com.programacion.distribuida.service;

import com.programacion.distribuida.client.UsersRestClient;
import com.programacion.distribuida.db.Todo;
import com.programacion.distribuida.dto.DtoTodo;
import com.programacion.distribuida.repo.TodoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class TodoServiceImpl implements TodoService {

    @Inject
    TodoRepository todoRepository;

    @Inject
    @RestClient
    UsersRestClient usersRestClient;

    public List<DtoTodo> findAll() {
        return todoRepository.streamAll()
                .map(it -> DtoTodo.builder()
                        .id(it.getId())
                        .title(it.getTitle())
                        .userId(it.getUserId())
                        .completed(it.getCompleted())
                        .build())
                .map(it->{
                    var user = usersRestClient.findById(it.getUserId());
                    it.setUsername(user.getUsername());
                    return it;
                })
                .toList();
    }

    public Optional<DtoTodo> findByIdOptional(Integer id) {
        return todoRepository.findByIdOptional(id)
                .map(it -> DtoTodo.builder().id(it.getId()).title(it.getTitle()).userId(it.getUserId()).completed(it.getCompleted()).build())
                .map(it->{
                    var user = usersRestClient.findById(it.getUserId());
                    it.setUsername(user.getUsername());
                    return it;
                });
    }

    public void persist(DtoTodo obj) {

        Todo item = new Todo();
        item.setId(obj.getId());
        item.setTitle(obj.getTitle());
        item.setUserId(obj.getUserId());
        item.setCompleted(obj.getCompleted());

        todoRepository.persist(item);
    }

    public void deleteById(Integer id) {
        todoRepository.deleteById(id);
    }
}
