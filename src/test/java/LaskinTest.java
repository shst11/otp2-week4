import org.example.Laskin;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Laskin calculator = new Laskin();

    @Test
    void testAdd() {
        assertEquals(10, calculator.add(7, 3));
        assertEquals(-4, calculator.add(-1, -3));
    }

    @Test
    void testSubtract() {
        assertEquals(4, calculator.subtract(7, 3));
        assertEquals(2, calculator.subtract(-1, -3));
    }

    @Test
    void testMultiply() {
        assertEquals(21, calculator.multiply(7, 3));
        assertEquals(3, calculator.multiply(-1, -3));
    }

    @Test
    void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
        assertEquals(-2, calculator.divide(-6, 3));
    }

    @Test
    void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(5, 0);
        });
        assertEquals("Cannot divide by zero.", exception.getMessage());
    }
}
