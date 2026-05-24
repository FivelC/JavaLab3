package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Ram {
    List<Integer> memory = new ArrayList<>();

    public Ram(int size) {
        for (int i = 0; i < size; i++){
            memory.add(null);
        }
    }


    public int getValue(int address){
        try {
            return memory.get(address - 1);
        } catch (Exception e) {
            throw new RuntimeException("Access to empty data slot!");
        }
    }

    public void setValue(int address, int value){
        memory.set(address - 1, value);
    }

    public int getRealSize(){
        AtomicInteger counter = new AtomicInteger(0);
        memory.forEach(i ->{
            if (i != null) {
                counter.incrementAndGet();
            }
        });
        return counter.get();
    }
}
