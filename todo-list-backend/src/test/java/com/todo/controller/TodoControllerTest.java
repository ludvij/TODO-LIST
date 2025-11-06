package com.todo.controller;

import com.todo.services.TodoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest
@ContextConfiguration(classes = TodoController.class)
public class TodoControllerTest {

    @Autowired
    private MockMvc mock_mvc;

    @MockBean
    private TodoService todoService;

    @Test
    public void testGetTodos() throws Exception
    {
        mock_mvc.perform(get("/todo").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testRemoveTodo() throws Exception
    {
        mock_mvc.perform(delete("/todo/1"))
                .andExpect(status().is(HttpStatus.NO_CONTENT.value()));
    }
}
