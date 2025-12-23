package ru.luchkinds.app.service.filter;

import org.junit.jupiter.api.Test;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

import static org.junit.jupiter.api.Assertions.*;

class FloatHandlerTest {

    @Test
    void canHandle_float() {
        var handler = new FloatHandler(null, new StatisticRegistry());

        assertTrue(handler.canHandle("10.5"));
        assertTrue(handler.canHandle("-3.14"));
        assertFalse(handler.canHandle("10"));
        assertFalse(handler.canHandle("abc"));
    }
}