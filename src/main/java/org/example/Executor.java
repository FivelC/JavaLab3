package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Executor {
    IProcessor processor;

    public Executor(IProcessor processor) {
        this.processor = processor;
    }

    public void run(Program program){
        List<CommandLine> commandLines = new ArrayList<>();
        for (CommandLine c : program){
            commandLines.add(c);
        }
        processor.exec(commandLines);
    }
}
