package com.example.temperature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureTest {
    @Test
    void convertsKnownReferencePoints() {
        double[][] pairs = {{0, 32}, {100, 212}, {-40, -40}, {25, 77}, {-10.5, 13.1}};
        for (double[] pair : pairs) {
            assertEquals(pair[1], new Celsius(pair[0]).toFahrenheit(), 0.000001);
            assertEquals(pair[0], new Fahrenheit(pair[1]).toCelsius(), 0.000001);
        }
    }

    @Test
    void roundTripsTemperatures() {
        for (double value : new double[] {-273.15, -40, 0, 12.345, 1000}) {
            double converted = new Celsius(value).toFahrenheit();
            assertEquals(value, new Fahrenheit(converted).toCelsius(), 0.000001);
        }
    }

    @Test
    void rejectsNonFiniteInput() {
        for (double invalid : new double[] {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> new Celsius(invalid));
            assertThrows(IllegalArgumentException.class, () -> new Fahrenheit(invalid));
        }
    }

    @Test
    void settersValidateWithoutChangingExistingValues() {
        Celsius celsius = new Celsius(10);
        Fahrenheit fahrenheit = new Fahrenheit(50);
        assertThrows(IllegalArgumentException.class, () -> celsius.setValue(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> fahrenheit.setValue(Double.NaN));
        assertEquals(10, celsius.getValue());
        assertEquals(50, fahrenheit.getValue());
        celsius.setValue(20);
        fahrenheit.setValue(68);
        assertEquals(68, celsius.toFahrenheit(), 0.000001);
        assertEquals(20, fahrenheit.toCelsius(), 0.000001);
    }

    @Test
    void rejectsOverflowInsteadOfDisplayingInfinity() {
        assertThrows(IllegalArgumentException.class, () -> new Celsius(Double.MAX_VALUE).toFahrenheit());
        assertThrows(IllegalArgumentException.class, () -> new Fahrenheit(Double.MAX_VALUE).toCelsius());
    }
}
