package edu.unac;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TrafficFineCalculatorTest {
    private static final double UVB_VALUE = 12110;
    private static final double DELTA = 0.0001;
    @Test
    void shouldCalculateWithoutDiscountCourseNotMade(){
        double result = TrafficFineCalculator.calculateAmountToPay(
                "A", 3, false);

        Assertions.assertEquals(13.95 * UVB_VALUE, result);
    }

    @Test
    void shouldApply25PercentDiscountWhenBetween6And20Days(){
        double result = TrafficFineCalculator.calculateAmountToPay(
                "A", 10, true);

        Assertions.assertEquals(13.95 * UVB_VALUE * 0.75, result, DELTA);
    }

    @Test
    void shouldApply50PercentDiscountWhenLessThan5Day(){
        double result = TrafficFineCalculator.calculateAmountToPay(
                "A", 5, true);

        Assertions.assertEquals(13.95 * UVB_VALUE * 0.5, result, DELTA);
    }
}