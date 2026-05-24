package org.example;

public class PrintCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        System.out.printf("R1: %d; R2: %d; R3: %d; R4: %d",
                processor.getRegisterValue("R1"),
                processor.getRegisterValue("R2"),
                processor.getRegisterValue("R3"),
                processor.getRegisterValue("R4"));
    }
}