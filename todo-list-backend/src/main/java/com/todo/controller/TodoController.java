package com.todo.controller;

import com.todo.entities.Todo;
import com.todo.services.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/todo")
public class TodoController {

    private final TodoService todo_service;

    @Autowired
    public TodoController(TodoService todo_service) {
        this.todo_service = todo_service;
    }


    @GetMapping()
    public List<Todo> GetTodos()
    {
        return todo_service.getTodos();
    }

    @DeleteMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id)
    {
        todo_service.removeTodo(id);
    }
}
