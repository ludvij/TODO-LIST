package com.todo.entities;

import org.yaml.snakeyaml.error.Mark;

import javax.persistence.*;

@Entity
@Table(name = "todo")
public class Todo {
    @Id
    private long id;

    private String task;

    private int priority;


    public Todo() {}

    public Todo(Long id, String task, int priority)
    {
        this.id = id;
        this.task = task;
        this.priority = priority;
    }

    public long getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    public String getTask() {
        return task;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setTask(String task) {
        this.task = task;
    }
}
