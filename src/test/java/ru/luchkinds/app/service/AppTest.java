package ru.luchkinds.app.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.luchkinds.app.cli.CommandLineOptions;
import ru.luchkinds.app.service.statistic.ShortStatisticPrinter;
import ru.luchkinds.app.service.statistic.StatisticPrinter;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @TempDir
    Path tempDir;

    @Test
    void full_pipeline_works() throws Exception {
        var input = tempDir.resolve("input.txt");

        Files.writeString(input, """
                1
                2.5
                abc
                10
                """);

        var opts = new CommandLineOptions(
            List.of(input),
            tempDir,
            "",
            false,
            CommandLineOptions.StatisticMode.SHORT
        );

        new App().run(opts);

        assertTrue(Files.exists(tempDir.resolve("integers.txt")));
        assertTrue(Files.exists(tempDir.resolve("floats.txt")));
        assertTrue(Files.exists(tempDir.resolve("strings.txt")));
    }

    @Test
    void short_printer_outputs_counts() {
        var statistic = new StatisticRegistry();
        statistic.getIntegerStats().accept(1L);

        var out = new ByteArrayOutputStream();
        var printer =
            new ShortStatisticPrinter(new PrintStream(out));

        printer.print(statistic);

        assertTrue(out.toString().contains("Integers: 1"));
    }
}