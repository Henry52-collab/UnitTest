package com.example.unittest;



import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ConverterUtilTest {
    @Test
    public void testConvertCelsiusToFahrenheit() {
        float actual = ConverterUtil.convertCelsiusToFahrenheit(100);
        float expected = 200;
        assertEquals(expected, actual, 0.001);
    }

    @Test
    public void testConvertFahrenheitToCelsius() {
        float actual = ConverterUtil.convertFahrenheitToCelsius(212);
        float expected = 100;
        assertEquals(expected, actual, 0.001);
    }
}
