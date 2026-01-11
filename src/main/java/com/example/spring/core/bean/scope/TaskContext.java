package com.example.spring.core.bean.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
@Scope("prototype")
public class TaskContext {
    private final Integer id;


    public TaskContext() {
        this.id = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE);
    }

    public Integer getId() {
        return id;
    }

    @Override
    public String toString() {
        return "TaskContext{" +
                "id=" + id +
                '}';
    }
}
