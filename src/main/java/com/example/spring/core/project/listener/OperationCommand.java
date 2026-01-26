package com.example.spring.core.project.listener;

import com.example.spring.core.project.listener.Command;

public interface OperationCommand {
    void execute();
    Command getCommand();
}
