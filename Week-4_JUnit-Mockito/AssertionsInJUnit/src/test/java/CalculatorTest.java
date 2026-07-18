import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    void testTrue() {
        assertTrue(10 > 5);
    }

    @Test
    void testFalse() {
        assertFalse(5 > 10);
    }

    @Test
    void testNull() {
        String value = null;
        assertNull(value);
    }

    @Test
    void testNotNull() {
        String value = "JUnit";
        assertNotNull(value);
    }
}