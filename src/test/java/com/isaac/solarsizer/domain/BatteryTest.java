package com.isaac.solarsizer.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BatteryTest {

    private static final double DELTA = 1e-9;

    @Test
    void createsValidBatteryAndComputesMinSoc() {
        Battery battery = new Battery(10.0, 0.8, 0.95, 0.90);

        assertEquals(10.0, battery.getCapacityKwh(), DELTA);
        assertEquals(0.8, battery.getDepthOfDischarge(), DELTA);
        assertEquals(0.95, battery.getChargeEfficiency(), DELTA);
        assertEquals(0.90, battery.getDischargeEfficiency(), DELTA);
        assertEquals(2.0, battery.getMinSocKwh(), DELTA);
    }

    @Test
    void allowsUpperBoundOfOneForUnitRangeParameters() {
        Battery battery = new Battery(5.0, 1.0, 1.0, 1.0);

        assertEquals(0.0, battery.getMinSocKwh(), DELTA);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -5.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidCapacity(double invalidCapacity) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Battery(invalidCapacity, 0.8, 0.95, 0.95)
        );
        assertEquals("capacityKwh must be greater than 0", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.2, 1.01, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidDepthOfDischarge(double invalidDod) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Battery(10.0, invalidDod, 0.95, 0.95)
        );
        assertEquals("depthOfDischarge must be in the range (0, 1]", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.1, 1.5, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidChargeEfficiency(double invalidEfficiency) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Battery(10.0, 0.8, invalidEfficiency, 0.95)
        );
        assertEquals("chargeEfficiency must be in the range (0, 1]", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.1, 1.5, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidDischargeEfficiency(double invalidEfficiency) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Battery(10.0, 0.8, 0.95, invalidEfficiency)
        );
        assertEquals("dischargeEfficiency must be in the range (0, 1]", exception.getMessage());
    }
}
