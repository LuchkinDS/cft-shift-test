package ru.luchkinds.app.service.filter;

import ru.luchkinds.app.service.OutputContext;
import ru.luchkinds.app.service.DataType;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

public class IntegerHandler implements DataHandler {

    private final OutputContext output;
    private final StatisticRegistry statistics;

    public IntegerHandler(OutputContext output, StatisticRegistry statistics) {
        this.output = output;
        this.statistics = statistics;
    }

    @Override
    public boolean canHandle(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void handle(String value) throws Exception {
        var v = Long.parseLong(value);
        output.writeInteger(value);
        statistics.getIntegerStats().accept(v);
    }

    @Override
    public DataType type() {
        return DataType.INTEGER;
    }
}