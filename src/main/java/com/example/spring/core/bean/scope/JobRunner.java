package com.example.spring.core.bean.scope;


import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class JobRunner {

//    private final TaskContext taskContext;
    private final ObjectProvider<TaskContext> taskContext;

    public JobRunner(ObjectProvider<TaskContext> taskContext) {
        this.taskContext = taskContext;
    }

    public void runOnce() {
        TaskContext task= taskContext.getObject();
        System.out.println(task.getId());
    }
}
