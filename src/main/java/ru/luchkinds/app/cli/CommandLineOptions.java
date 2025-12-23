package ru.luchkinds.app.cli;

import java.nio.file.Path;
import java.util.List;

public class CommandLineOptions {

    public enum StatisticMode { NONE, SHORT, FULL }

    private final List<Path> inputFiles;
    private final Path outputDir;
    private final String prefix;
    private final boolean append;
    private final StatisticMode statisticMode;

    public CommandLineOptions(
        List<Path> inputFiles,
        Path outputDir,
        String prefix,
        boolean append,
        StatisticMode statsMode
    ) {
        this.inputFiles = inputFiles;
        this.outputDir = outputDir;
        this.prefix = prefix;
        this.append = append;
        this.statisticMode = statsMode;
    }

    public List<Path> getInputFiles() { return inputFiles; }
    public Path getOutputDir() { return outputDir; }
    public String getPrefix() { return prefix; }
    public boolean isAppend() { return append; }
    public StatisticMode getStatisticMode() { return statisticMode; }
}