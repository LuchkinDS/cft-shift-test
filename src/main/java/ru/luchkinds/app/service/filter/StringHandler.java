package ru.luchkinds.app.service.filter;

import ru.luchkinds.app.service.OutputContext;
import ru.luchkinds.app.service.DataType;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

public class StringHandler implements DataHandler {

    private final OutputContext output;
    private final StatisticRegistry statistics;

    public StringHandler(OutputContext output, StatisticRegistry statistics) {
        this.output = output;
        this.statistics = statistics;
    }

    @Override
    public boolean canHandle(String value) {
        return true;
    }

    @Override
    public void handle(String value) throws Exception {
        output.writeString(value);
        statistics.getStringStats().accept(value);
    }

    @Override
    public DataType type() {
        return DataType.STRING;
    }
}