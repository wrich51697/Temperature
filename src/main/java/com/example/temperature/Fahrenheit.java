package com.example.temperature;

/** Coursework conversion model. Finite numbers are required; no physical-range policy is imposed. */
public class Fahrenheit {
    private double value;

    public Fahrenheit(double value) {
        setValue(value);
    }

    public double toCelsius() {
        double converted = (value - 32.0) * 5.0 / 9.0;
        if (!Double.isFinite(converted)) {
            throw new IllegalArgumentException("Temperature is too large to convert.");
        }
        return converted;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Enter a finite temperature.");
        }
        this.value = value;
    }
}
