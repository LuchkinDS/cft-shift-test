package ru.luchkinds.app.service.statistic;

public class StringStatistic extends Statistic<String> {

    private int minLength = Integer.MAX_VALUE;
    private int maxLength = 0;

    @Override
    protected void update(String value) {
        var len = value.length();
        minLength = Math.min(minLength, len);
        maxLength = Math.max(maxLength, len);
    }

    @Override
    public String fullReport() {
        return String.format(
            "count=%d, minLength=%d, maxLength=%d",
            count, minLength, maxLength
        );
    }

    public int getMinLength() {
        return minLength;
    }

    public int getMaxLength() {
        return maxLength;
    }
}