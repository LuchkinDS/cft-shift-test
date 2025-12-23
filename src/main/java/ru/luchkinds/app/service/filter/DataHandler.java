package ru.luchkinds.app.service.filter;

import ru.luchkinds.app.service.DataType;

public interface DataHandler {
    boolean canHandle(String value);
    void handle(String value) throws Exception;
    DataType type();
}