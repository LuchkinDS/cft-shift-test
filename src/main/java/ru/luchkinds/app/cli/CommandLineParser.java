package ru.luchkinds.app.cli;

import ru.luchkinds.app.exception.InvalidArgumentsException;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CommandLineParser {

    public static CommandLineOptions parse(String[] args) {
        if (args.length == 0) {
            throw new InvalidArgumentsException("Не заданы входные файлы");
        }

        List<Path> inputFiles = new ArrayList<>();
        Path outputDir = Path.of(".");
        String prefix = "";
        boolean append = false;
        CommandLineOptions.StatisticMode statsMode = CommandLineOptions.StatisticMode.NONE;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-o":
                    outputDir = Path.of(args[++i]);
                    break;
                case "-p":
                    prefix = args[++i];
                    break;
                case "-a":
                    append = true;
                    break;
                case "-s":
                    statsMode = CommandLineOptions.StatisticMode.SHORT;
                    break;
                case "-f":
                    statsMode = CommandLineOptions.StatisticMode.FULL;
                    break;
                default:
                    inputFiles.add(Path.of(args[i]));
            }
        }

        if (inputFiles.isEmpty()) {
            throw new InvalidArgumentsException("Не указаны входные файлы");
        }

        return new CommandLineOptions(inputFiles, outputDir, prefix, append, statsMode);
    }
}