package ru.luchkinds.app.service.statistic;

import java.io.PrintStream;

public class FullStatisticPrinter implements StatisticPrinter {

    private final PrintStream out;

    public FullStatisticPrinter(PrintStream out) {
        this.out = out;
    }

    @Override
    public void print(StatisticRegistry registry) {
        out.println("Integers: " + registry.getIntegerStats().fullReport());
        out.println("Floats: " + registry.getFloatStats().fullReport());
        out.println("Strings: " + registry.getStringStats().fullReport());
    }
}