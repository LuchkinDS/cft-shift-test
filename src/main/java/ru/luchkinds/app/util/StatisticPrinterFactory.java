package ru.luchkinds.app.util;

import ru.luchkinds.app.cli.CommandLineOptions;
import ru.luchkinds.app.service.statistic.FullStatisticPrinter;
import ru.luchkinds.app.service.statistic.NoOptionsStatisticPrinter;
import ru.luchkinds.app.service.statistic.ShortStatisticPrinter;
import ru.luchkinds.app.service.statistic.StatisticPrinter;

import java.io.PrintStream;

public class StatisticPrinterFactory {

    public static StatisticPrinter create(
        CommandLineOptions.StatisticMode mode,
        PrintStream out
    ) {
        return switch (mode) {
            case SHORT -> new ShortStatisticPrinter(out);
            case FULL  -> new FullStatisticPrinter(out);
            case NONE  -> new NoOptionsStatisticPrinter();
        };
    }
}