package com.example.spring.core.project.listener;

public interface OperationCommand {
    void execute();

    Command getCommand();
}
