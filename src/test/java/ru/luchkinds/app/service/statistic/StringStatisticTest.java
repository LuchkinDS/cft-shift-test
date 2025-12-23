package ru.luchkinds.app.service.statistic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringStatisticsTest {

    @Test
    void tracks_string_lengths() {
        var statistic = new StringStatistic();

        statistic.accept("a");
        statistic.accept("abcd");

        assertEquals(2, statistic.getCount());
        assertEquals(1, statistic.getMinLength());
        assertEquals(4, statistic.getMaxLength());
    }
}