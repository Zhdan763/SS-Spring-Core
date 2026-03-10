package com.example.spring.core.project.listener;

import org.springframework.stereotype.Component;

@Component
public class ExitCommand implements OperationCommand {

    public ExitCommand() {
    }

    @Override
    public void execute() {
        System.out.println("Program finished");
        throw new com.example.spring.core.project.exceptions.ExitCommand();
    }

    @Override
    public Command getCommand() {
        return Command.EXIT;
    }
}
