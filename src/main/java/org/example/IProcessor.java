package org.example;

import java.util.List;

public interface IProcessor {
    void exec(List<CommandLine> commands);

    void setNextIndex(int value);

    int getRegisterValue(String register);

    void setRegisterValue(String register, int value);

    int getRamValue(int cell);

    void setRamValue(int cell, int value);
}
