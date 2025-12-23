package ru.luchkinds.app.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedWriter;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileWriterFactoryTest {

    @TempDir
    Path tempDir;

    @Test
    void creates_file_successfully() throws Exception {
        FileWriterFactory factory =
            new FileWriterFactory(tempDir, "test_", false);

        BufferedWriter writer = factory.create("out.txt");
        writer.write("hello");
        writer.close();

        assertTrue(tempDir.resolve("test_out.txt").toFile().exists());
    }
}