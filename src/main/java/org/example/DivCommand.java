package org.example;

public class DivCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRegisterValue("R4", processor.getRegisterValue("R1") / processor.getRegisterValue("R2"));
    }
}
