package org.example;

import java.util.*;

public class Processor implements IProcessor {
    Map<String, Integer> registers = new HashMap<>(
            Map.of("R1", 0, "R2", 0, "R3", 0, "R4", 0)
    );
    private Ram memory;
    private int indexJump = -1;

    CommandRegistry commandRegistry = new CommandRegistry();

    public Processor(Ram memory) {
        this.memory = memory;
    }

    @Override
    public void exec(List<CommandLine> commands) {
        for (int i = 0; i < commands.size(); i++) {
            if (indexJump != -1) {
                i = indexJump;
                indexJump = -1;
            }
            execCommand(commands.get(i));
        }
    }

    private void execCommand(CommandLine command) {
        commandRegistry.get(command.getInstruction()).execute(this, command.getArgs());
    }

    public void setNextIndex(int value){
        indexJump = value;
    }

    @Override
    public int getRegisterValue(String register) {
        return registers.get(register);
    }

    @Override
    public void setRegisterValue(String register, int value) {
        registers.put(register, value);
    }

    @Override
    public int getRamValue(int cell) {
        return memory.getValue(cell);
    }

    @Override
    public void setRamValue(int cell, int value) {
        memory.setValue(cell, value);
    }
}
