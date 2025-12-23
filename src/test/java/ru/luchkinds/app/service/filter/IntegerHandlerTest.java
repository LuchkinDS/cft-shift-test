package ru.luchkinds.app.service.filter;

import org.junit.jupiter.api.Test;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

import static org.junit.jupiter.api.Assertions.*;

class IntegerHandlerTest {
    @Test
    void canHandle_integer() {
        var handler = new IntegerHandler(null, new StatisticRegistry());

        assertTrue(handler.canHandle("10"));
        assertTrue(handler.canHandle("-5"));
        assertFalse(handler.canHandle("10.5"));
        assertFalse(handler.canHandle("abc"));
    }
}