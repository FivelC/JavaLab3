package org.example;

public class MvCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRegisterValue(args[0], processor.getRegisterValue(args[1]));
    }
}
