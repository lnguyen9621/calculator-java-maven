package com.calculator;

public class Calculator {

    private double memory = 0.0;

    /**
     * Adds two integers.
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts b from a.
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides two doubles. Throws IllegalArgumentException if attempting to divide by zero.
     */
    public double divide(double dividend, double divisor) {
        if (divisor == 0.0) {
            throw new IllegalArgumentException("Division by zero is undefined.");
        }
        return dividend / divisor;
    }

    /**
     * Calculates the square root of a number. Cannot evaluate negative numbers.
     */
    public double squareRoot(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("Cannot calculate the square root of a negative number.");
        }
        return Math.sqrt(number);
    }

    // --- Memory Management Features ---

    public void saveToMemory(double value) {
        this.memory = value;
    }

    public double getMemory() {
        return this.memory;
    }

    public void clearMemory() {
        this.memory = 0.0;
    }
}