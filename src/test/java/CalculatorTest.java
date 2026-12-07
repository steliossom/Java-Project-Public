import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAddPositiveNumbers() {
        int result = calculator.add(5, 10);
        assertEquals(15, result, "Adding 5 and 10 should equal 15");
    }

    @Test
    void testAddNegativeNumbers() {
        int result = calculator.add(-5, -10);
        assertEquals(-15, result, "Adding -5 and -10 should equal -15");
    }

    @Test
    void testAddPositiveAndNegativeNumber() {
        int result = calculator.add(5, -10);
        assertEquals(-5, result, "Adding 5 and -10 should equal -5");
    }

    @Test
    void testAddZero() {
        int resultWithZeroA = calculator.add(0, 10);
        assertEquals(10, resultWithZeroA, "Adding 0 and 10 should equal 10");

        int resultWithZeroB = calculator.add(10, 0);
        assertEquals(10, resultWithZeroB, "Adding 10 and 0 should equal 10");

        int resultWithBothZero = calculator.add(0, 0);
        assertEquals(0, resultWithBothZero, "Adding 0 and 0 should equal 0");
    }

    @Test
    void testAddLargeNumbers() {
        int result = calculator.add(Integer.MAX_VALUE, 1);
        assertEquals(Integer.MIN_VALUE, result, "Adding Integer.MAX_VALUE and 1 should overflow and equal Integer.MIN_VALUE");
    }

    @Test
    void testAddLargeNegativeNumbers() {
        int result = calculator.add(Integer.MIN_VALUE, -1);
        assertEquals(Integer.MAX_VALUE, result, "Adding Integer.MIN_VALUE and -1 should overflow and equal Integer.MAX_VALUE");
    }
}