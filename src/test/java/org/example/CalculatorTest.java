package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    public void testPlus_positive() {
        double plus = calculator.plus(5, 7);
        assertEquals(12, plus);
    }

    @Test
    public void testPlus_negative() {
        double plus = calculator.plus(-5, -7);
        assertEquals(-12, plus);
    }

    @Test
    public void testPlus_zero() {
        double plus = calculator.plus(0, 0);
        assertEquals(0, plus);
    }

    @Test
    public void testPlus_mixed() {
        double plus = calculator.plus(-5, 7);
        assertEquals(2, plus);
    }

    @Test
    public void testMinus_positive() {
        double minus = calculator.minus(5, 7);
        assertEquals(-2, minus);
    }

    @Test
    public void testMinus_negative() {
        double minus = calculator.minus(-5, -7);
        assertEquals(2, minus);
    }

    @Test
    public void testMinus_zero() {
        double minus = calculator.minus(0, 0);
        assertEquals(0, minus);
    }

    @Test
    public void testMinus_mixed() {
        double minus = calculator.minus(-5, 7);
        assertEquals(-12, minus);
    }

    @Test
    public void testMultiply_positive() {
        double multiply = calculator.multiply(0.1, 0.2);
        assertEquals(0.02, multiply, 1e-9);
    }

    @Test
    public void testMultiply_negative() {
        double multiply = calculator.multiply(-5, -7);
        assertEquals(35, multiply);
    }

    @Test
    public void testMultiply_zero() {
        double multiply = calculator.multiply(0, 7);
        assertEquals(0, multiply);
    }

    @Test
    public void testMultiply_mixed() {
        double multiply = calculator.multiply(-5, 7);
        assertEquals(-35, multiply);
    }

    @Test
    public void testDivine_positive() {
        double divine = calculator.divine(8, 2);
        assertEquals(4, divine);
    }

    @Test
    public void testDivine_negative() {
        double divine = calculator.divine(-8, -2);
        assertEquals(4, divine);
    }

    @Test
    public void testDivine_zeroNumeral() {
        double divine = calculator.divine(0, 2);
        assertEquals(0, divine);
    }

    @Test
    public void testDivine_zeroDenominator() {
        assertThrows(ArithmeticException.class, () -> calculator.divine(8, 0));
    }

    @Test
    public void testDivine_mixed() {
        double divine = calculator.divine(-8, 2);
        assertEquals(-4, divine);
    }
}
