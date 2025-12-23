package ru.luchkinds.app.service.filter;

import ru.luchkinds.app.service.OutputContext;
import ru.luchkinds.app.service.DataType;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

public class FloatHandler implements DataHandler {

    private final OutputContext output;
    private final StatisticRegistry statistics;

    public FloatHandler(OutputContext output, StatisticRegistry statistics) {
        this.output = output;
        this.statistics = statistics;
    }

    @Override
    public boolean canHandle(String value) {
        try {
            if (value.contains(".")) {
                Double.parseDouble(value);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void handle(String value) throws Exception {
        double v = Double.parseDouble(value);
        output.writeFloat(value);
        statistics.getFloatStats().accept(v);
    }

    @Override
    public DataType type() {
        return DataType.FLOAT;
    }
}