package org.example;

public class Main {
    public static void main(String[] args) {
        Ram memory = new Ram(1024);
        Program prog = new Program(memory);
//        prog.add(new CommandLine("init", "10", "20"));
//        prog.add(new CommandLine("init", "11", "25"));
//        prog.add(new CommandLine("ld", "R1", "10"));
//        prog.add(new CommandLine("ld", "R2", "11"));
//        prog.add(new CommandLine("ld", "R3", "11"));
//        prog.add(new CommandLine("add"));
//        prog.add(new CommandLine("mv", "R1", "R4"));
//        prog.add(new CommandLine("add"));
//        prog.add(new CommandLine("print"));
//        for (CommandLine c : prog) System.out.println(c);
//        System.out.println(prog.mostPopularInstruction()); // ld

        prog.add(new CommandLine("init", "10", "1"));
        prog.add(new CommandLine("init", "11", "1"));
        prog.add(new CommandLine("init", "12", "4"));
        prog.add(new CommandLine("ld", "R1", "10"));
        prog.add(new CommandLine("ld", "R2", "11"));
        prog.add(new CommandLine("ld", "R3", "12"));
        prog.add(new CommandLine("add"));
        prog.add(new CommandLine("mv", "R1", "R4"));
        prog.add(new CommandLine("jump", "R4<R3", "7"));
        prog.add(new CommandLine("print"));
        System.out.println(prog.mostPopularInstruction());
        System.out.println(prog.getInstructionsDecendingOrder());


        IProcessor cpu = BProcessor.build(memory);
        Executor exec = new Executor(cpu);
        exec.run(prog);
    }
}