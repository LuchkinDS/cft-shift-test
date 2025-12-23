package ru.luchkinds.app.cli;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CommandLineParserTest {

    @ParameterizedTest
    @ValueSource(strings = {
        "file1.txt",
        "file1.txt file2.txt"
    })
    void parses_input_files(String argLine) {
        var opts =
            CommandLineParser.parse(argLine.split(" "));

        assertFalse(opts.getInputFiles().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "-o",
        "-p"
    })
    void option_without_value_fails(String option) {
        assertThrows(
            RuntimeException.class,
            () -> CommandLineParser.parse(new String[]{option})
        );
    }
}