package ru.luchkinds.app.service.statistic;

public class IntegerStatistic extends Statistic<Long> {

    private double min = Long.MAX_VALUE;
    private double max = Long.MIN_VALUE;
    private double sum = 0;

    @Override
    protected void update(Long value) {
        min = Math.min(min, value);
        max = Math.max(max, value);
        sum += value;
    }

    @Override
    public String fullReport() {
        return String.format(
            "count=%d, min=%f, max=%f, sum=%f, avg=%f",
            count, min, max, sum, sum / count
        );
    }
}