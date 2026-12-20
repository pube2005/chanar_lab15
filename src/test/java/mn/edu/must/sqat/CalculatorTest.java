package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    void multiplyByNegative() {
        assertEquals(-15, calc.multiply(5, -3));
    }

    @Test
    void divideEvenly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    void divideByOne() {
        assertEquals(7, calc.divide(7, 1));
    }

    @Test
    void divideByNegativeOne() {
        assertEquals(-7, calc.divide(7, -1));
    }

    @Test
    void divideByZeroThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> calc.divide(7, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    void percentOfKeepsFractionalPart() {
        assertEquals(12.5, calc.percentOf(1, 8), 1e-9);
    }

    @Test
    void percentOfZeroDenominatorReturnsZero() {
        assertEquals(0.0, calc.percentOf(5, 0));
    }

    @Test
    void percentOfLargeValuesAvoidsIntegerOverflow() {
        assertEquals(100.0, calc.percentOf(Integer.MAX_VALUE, Integer.MAX_VALUE), 1e-9);
    }
}
