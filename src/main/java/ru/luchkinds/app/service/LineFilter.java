package ru.luchkinds.app.service;

import ru.luchkinds.app.service.filter.DataHandler;

import java.util.List;

public class LineFilter {

    private final List<DataHandler> handlers;

    public LineFilter(List<DataHandler> handlers) {
        this.handlers = handlers;
    }

    public void filter(String line) {
        for (DataHandler h : handlers) {
            if (h.canHandle(line)) {
                try {
                    h.handle(line);
                } catch (Exception e) {
                    System.err.println("Ошибка обработки строки: " + line);
                }
                return;
            }
        }
    }
}