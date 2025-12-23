package ru.luchkinds.app.service.statistic;

public class StatisticRegistry {

    private final IntegerStatistic integerStatistic = new IntegerStatistic();
    private final FloatStatistic floatStatistic = new FloatStatistic();
    private final StringStatistic stringStatistic = new StringStatistic();

    public IntegerStatistic getIntegerStats() { return integerStatistic; }
    public FloatStatistic getFloatStats() { return floatStatistic; }
    public StringStatistic getStringStats() { return stringStatistic; }
}