package org.example;

public class Calculator {
    public double plus(double a, double b) {
        return a + b;
    }

    public double minus(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divine(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Denominator can not be 0");
        }
        return a / b;
    }
}
