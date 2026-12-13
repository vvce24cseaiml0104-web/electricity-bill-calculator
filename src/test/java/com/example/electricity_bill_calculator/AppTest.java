
package com.example.electricity_bill_calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testLowUnits() {
        assertEquals(100.0, App.calculateBill(50));
    }

    @Test
    public void testMediumUnits() {
        assertEquals(350.0, App.calculateBill(150));
    }

    @Test
    public void testHighUnits() {
        assertEquals(750.0, App.calculateBill(250));
    }

    @Test
    public void testZeroUnits() {
        assertEquals(0.0, App.calculateBill(0));
    }

    @Test
    public void testNegativeUnits() {
        assertThrows(
            IllegalArgumentException.class,
            () -> App.calculateBill(-10)
        );
    }
}
