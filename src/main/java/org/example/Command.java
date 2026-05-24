package org.example;

public interface Command {
    void execute(IProcessor processor, String... args);
}
