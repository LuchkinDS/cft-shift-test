package ru.luchkinds.app.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.luchkinds.app.service.filter.DataHandler;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LineFilterTest {

    @Test
    void first_matching_handler_is_used() throws Exception {
        var handler1 = mock(DataHandler.class);
        var handler2 = mock(DataHandler.class);

        when(handler1.canHandle("123")).thenReturn(true);

        var filter = new LineFilter(List.of(handler1, handler2));

        filter.filter("123");

        verify(handler1).handle("123");
        verify(handler2, never()).handle(any());
    }

    @Test
    void handlers_are_checked_in_order() throws Exception {
        var handler1 = mock(DataHandler.class);
        var handler2 = mock(DataHandler.class);

        when(handler1.canHandle("abc")).thenReturn(false);
        when(handler2.canHandle("abc")).thenReturn(true);

        var filter = new LineFilter(List.of(handler1, handler2));

        filter.filter("abc");

        var inOrder = inOrder(handler1, handler2);
        inOrder.verify(handler1).canHandle("abc");
        inOrder.verify(handler2).canHandle("abc");
        inOrder.verify(handler2).handle("abc");
    }

    @Test
    void exception_in_handler_does_not_break_chain() throws Exception {
        var handler = mock(DataHandler.class);

        when(handler.canHandle("x")).thenReturn(true);
        doThrow(new RuntimeException("boom")).when(handler).handle("x");

        var filter = new LineFilter(List.of(handler));

        filter.filter("x");

        verify(handler).handle("x");
    }
}