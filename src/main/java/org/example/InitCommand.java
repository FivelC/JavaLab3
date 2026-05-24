package org.example;

public class InitCommand implements Command{
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRamValue(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
    }
}
