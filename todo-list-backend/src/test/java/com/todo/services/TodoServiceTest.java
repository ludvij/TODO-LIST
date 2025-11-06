package com.todo.services;

import com.todo.entities.Todo;
import com.todo.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TodoServiceTest {

    @Mock
    private TodoRepository todo_repository;

    @InjectMocks
    private TodoService todo_service;

    @Test
    public void findAll()
    {
        List<Todo> todo_mocks = List.of(
                new Todo(1L, "1", 1),
                new Todo(2L, "2", 2),
                new Todo(3L, "3", 3),
                new Todo(4L, "4", 4)
        );

        when(todo_repository.findAll()).thenReturn(todo_mocks);

        List<Todo> todos = todo_service.getTodos();

        assertEquals(4, todos.size());
        assertEquals(todo_mocks.get(0), todos.get(0));
        assertEquals(todo_mocks.get(1), todos.get(1));
        assertEquals(todo_mocks.get(2), todos.get(2));
        assertEquals(todo_mocks.get(3), todos.get(3));
    }

    @Test
    public void deleteById()
    {
        todo_service.removeTodo(1L);

        verify(todo_repository, times(1)).deleteById(1L);
    }
}
