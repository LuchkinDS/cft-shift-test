package ru.luchkinds.app;

import ru.luchkinds.app.cli.CommandLineOptions;
import ru.luchkinds.app.cli.CommandLineParser;
import ru.luchkinds.app.exception.BaseAppException;
import ru.luchkinds.app.service.App;

public class Main {
    public static void main(String[] args) {
        try {
            CommandLineOptions options = CommandLineParser.parse(args);
            new App().run(options);
        } catch (BaseAppException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Непредвиденная ошибка: " + e.getMessage());
        }
    }
}