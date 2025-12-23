package ru.luchkinds.app.service.statistic;

import java.io.PrintStream;

public class ShortStatisticPrinter implements StatisticPrinter {

    private final PrintStream out;

    public ShortStatisticPrinter(PrintStream out) {
        this.out = out;
    }

    @Override
    public void print(StatisticRegistry registry) {
        out.println("Integers: " + registry.getIntegerStats().getCount());
        out.println("Floats: " + registry.getFloatStats().getCount());
        out.println("Strings: " + registry.getStringStats().getCount());
    }
}