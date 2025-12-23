package ru.luchkinds.app.service;

import ru.luchkinds.app.cli.CommandLineOptions;
import ru.luchkinds.app.service.filter.FloatHandler;
import ru.luchkinds.app.service.filter.IntegerHandler;
import ru.luchkinds.app.service.filter.StringHandler;
import ru.luchkinds.app.service.statistic.StatisticRegistry;
import ru.luchkinds.app.util.FileWriterFactory;
import ru.luchkinds.app.util.StatisticPrinterFactory;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public void run(CommandLineOptions options) {
        var statistic = new StatisticRegistry();

        var writerFactory =
            new FileWriterFactory(options.getOutputDir(), options.getPrefix(), options.isAppend());

        var output = new OutputContext(writerFactory);

        var filter = new LineFilter(List.of(
            new IntegerHandler(output, statistic),
            new FloatHandler(output, statistic),
            new StringHandler(output, statistic)
        ));

        for (Path file : options.getInputFiles()) {
            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    filter.filter(line.trim());
                }
            } catch (Exception e) {
                System.err.println("Ошибка чтения файла: " + file);
            }
        }

        try {
            output.closeAll();
        } catch (Exception ignored) {}

        printStats(statistic, options.getStatisticMode());
    }

    private void printStats(StatisticRegistry statistic, CommandLineOptions.StatisticMode mode) {
        var printer =
            StatisticPrinterFactory.create(mode, System.out);

        printer.print(statistic);
    }
}