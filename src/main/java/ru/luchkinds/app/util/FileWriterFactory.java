package ru.luchkinds.app.util;

import ru.luchkinds.app.exception.OutputFileException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileWriterFactory {

    private final Path dir;
    private final String prefix;
    private final boolean append;

    public FileWriterFactory(Path dir, String prefix, boolean append) {
        this.dir = dir;
        this.prefix = prefix;
        this.append = append;
    }

    public BufferedWriter create(String name) {
        try {
            Files.createDirectories(dir);
            var file = dir.resolve(prefix + name);
            return Files.newBufferedWriter(
                file,
                StandardOpenOption.CREATE,
                append ? StandardOpenOption.APPEND : StandardOpenOption.TRUNCATE_EXISTING
            );
        } catch (IOException e) {
            throw new OutputFileException("Невозможно создать файл: " + name);
        }
    }
}