package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ExceptionTest {

    @Test
    void shouldThrowWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> {
            int ignored = 10 / 0;
        });
    }
}
