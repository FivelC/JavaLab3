package org.example;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class Program implements Iterable<CommandLine> {
    List<CommandLine> commandLines = new ArrayList<>();
    private Ram memory;

    public Program(Ram memory) {
        this.memory = memory;
    }

    @Override
    public Iterator<CommandLine> iterator() {
        return this.commandLines.iterator();
    }

    public void add(CommandLine command) {
        commandLines.add(command);
    }

    public String mostPopularInstruction() {
        Map<String, Integer> instructionCounter = getInstructionsUsages();

        AtomicReference<String> mostPopular = new AtomicReference<>("");
        AtomicInteger temp = new AtomicInteger(-1);
        instructionCounter.forEach((key, value) -> {
            if (value > temp.get()) {
                temp.set(value);
                mostPopular.set(key);
            }
        });
        return mostPopular.get();
    }

    public String memoryRange() {
        return "1-" + memory.getRealSize();
    }

    private Map<String, Integer> getInstructionsUsages() {
        Map<String, Integer> instructionCounter = new HashMap<>();
        commandLines.forEach(c -> {
            String instruction = c.getInstruction().toString().toLowerCase();
            if (instructionCounter.containsKey(instruction)) {
                instructionCounter.put(instruction, instructionCounter.get(instruction) + 1);
            } else {
                instructionCounter.put(instruction, 1);
            }
        });
        return instructionCounter;
    }

    public String getInstructionsDecendingOrder() {
        Map<String, Integer> instructionCounter = getInstructionsUsages();
        List<String> sortedKeys = instructionCounter.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        StringBuilder stringBuilder = new StringBuilder("");
        for (String s : sortedKeys){
            stringBuilder.append(s);
            stringBuilder.append(": ");
            stringBuilder.append(instructionCounter.get(s));
            stringBuilder.append(";\n");
        }
        return stringBuilder.toString();
    }
}
