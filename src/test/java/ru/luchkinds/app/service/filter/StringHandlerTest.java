package ru.luchkinds.app.service.filter;

import org.junit.jupiter.api.Test;
import ru.luchkinds.app.service.statistic.StatisticRegistry;

import static org.junit.jupiter.api.Assertions.*;

class StringHandlerTest {

    @Test
    void always_handles_string() {
        var handler = new StringHandler(null, new StatisticRegistry());

        assertTrue(handler.canHandle("abc"));
        assertTrue(handler.canHandle("123"));
        assertTrue(handler.canHandle(""));
    }
}