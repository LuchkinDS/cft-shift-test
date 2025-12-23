package ru.luchkinds.app.service;

import ru.luchkinds.app.util.FileWriterFactory;

import java.io.BufferedWriter;
import java.io.IOException;

public class OutputContext {

    private final FileWriterFactory factory;
    private BufferedWriter intWriter;
    private BufferedWriter floatWriter;
    private BufferedWriter stringWriter;

    public OutputContext(FileWriterFactory factory) {
        this.factory = factory;
    }

    public void writeInteger(String v) throws IOException {
        if (intWriter == null) intWriter = factory.create("integers.txt");
        intWriter.write(v);
        intWriter.newLine();
    }

    public void writeFloat(String v) throws IOException {
        if (floatWriter == null) floatWriter = factory.create("floats.txt");
        floatWriter.write(v);
        floatWriter.newLine();
    }

    public void writeString(String v) throws IOException {
        if (stringWriter == null) stringWriter = factory.create("strings.txt");
        stringWriter.write(v);
        stringWriter.newLine();
    }

    public void closeAll() throws IOException {
        if (intWriter != null) intWriter.close();
        if (floatWriter != null) floatWriter.close();
        if (stringWriter != null) stringWriter.close();
    }
}