package ru.luchkinds.app.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.luchkinds.app.cli.CommandLineOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppIT {

    @TempDir
    Path tempDir;

    @Test
    void full_pipeline_works() throws Exception {
        Path input = tempDir.resolve("input.txt");

        Files.writeString(input, """
            1
            2.5
            abc
            10
            """);

        CommandLineOptions opts = new CommandLineOptions(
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
}
