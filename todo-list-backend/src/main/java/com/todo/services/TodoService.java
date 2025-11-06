package com.todo.services;

import com.todo.entities.Todo;
import com.todo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TodoService {

    private final TodoRepository todo_repository;

    @Autowired
    public TodoService(TodoRepository todo_repository) {
        this.todo_repository = todo_repository;
    }

    public List<Todo> getTodos()
    {
        return (List<Todo>)todo_repository.findAll();
    }


    public void removeTodo(long id)
    {
        todo_repository.deleteById(id);
    }
}
