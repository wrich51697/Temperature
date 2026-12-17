package com.example.temperature;

/** Coursework conversion model. Finite numbers are required; no physical-range policy is imposed. */
public class Celsius {
    private double value;

    public Celsius(double value) {
        setValue(value);
    }

    public double toFahrenheit() {
        double converted = (value * 9.0 / 5.0) + 32.0;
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
