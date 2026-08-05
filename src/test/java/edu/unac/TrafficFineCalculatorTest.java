package edu.unac;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TrafficFineCalculatorTest {
    private static final double UVB_VALUE = 12110;
    @Test
    void shouldCalculateWithoutDiscountCourseNotMade(){
        double result = TrafficFineCalculator.calculateAmountToPay(
                "A", 3, false);

        Assertions.assertEquals(13.95 * UVB_VALUE, result);
    }
}