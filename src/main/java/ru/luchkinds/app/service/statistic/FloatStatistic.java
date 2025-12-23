package ru.luchkinds.app.service.statistic;

public class FloatStatistic extends Statistic<Double> {

    private double min = Double.MAX_VALUE;
    private double max = Double.MIN_VALUE;
    private double sum = 0;

    @Override
    protected void update(Double value) {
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