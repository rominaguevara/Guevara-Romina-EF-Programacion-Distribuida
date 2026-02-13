package com.programacion.distribuida.service;

import com.programacion.distribuida.dto.DtoTodo;
import java.util.List;
import java.util.Optional;

public interface TodoService {

    List<DtoTodo> findAll();

    Optional<DtoTodo> findByIdOptional(Integer id);

    void persist(DtoTodo obj);

    void deleteById(Integer id);
}
