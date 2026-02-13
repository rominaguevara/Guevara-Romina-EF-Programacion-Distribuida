package com.programacion.distribuida.rest;

import com.programacion.distribuida.dto.DtoTodo;
import com.programacion.distribuida.service.TodoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/todos")

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

@ApplicationScoped
public class TodoRest {

    @Inject
    TodoService todoService;

    @GET
    public List<DtoTodo> findAll() {
        return todoService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        return todoService.findByIdOptional(id)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @POST
    public void create(DtoTodo obj) {
        todoService.persist(obj);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id) {
        todoService.deleteById(id);
    }
}
