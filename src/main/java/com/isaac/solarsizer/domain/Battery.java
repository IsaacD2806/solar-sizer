package com.isaac.solarsizer.domain;

public class Battery {
    private final double capacityKwh;
    private final double depthOfDischarge;
    private final double chargeEfficiency;
    private final double dischargeEfficiency;
    private final double minSocKwh;

    public Battery(double capacityKwh, double depthOfDischarge, double chargeEfficiency, double dischargeEfficiency) {
        if (!Double.isFinite(capacityKwh) || capacityKwh <= 0.0) {
            throw new IllegalArgumentException("capacityKwh must be greater than 0");
        }
        requireInUnitRange(depthOfDischarge, "depthOfDischarge");
        requireInUnitRange(chargeEfficiency, "chargeEfficiency");
        requireInUnitRange(dischargeEfficiency, "dischargeEfficiency");

        this.capacityKwh = capacityKwh;
        this.depthOfDischarge = depthOfDischarge;
        this.chargeEfficiency = chargeEfficiency;
        this.dischargeEfficiency = dischargeEfficiency;
        this.minSocKwh = capacityKwh * (1.0 - depthOfDischarge);
    }

    private static void requireInUnitRange(double value, String fieldName) {
        if (!(value > 0.0 && value <= 1.0)) {
            throw new IllegalArgumentException(fieldName + " must be in the range (0, 1]");
        }
    }

    public double getCapacityKwh() {
        return capacityKwh;
    }

    public double getDepthOfDischarge() {
        return depthOfDischarge;
    }

    public double getChargeEfficiency() {
        return chargeEfficiency;
    }

    public double getDischargeEfficiency() {
        return dischargeEfficiency;
    }

    public double getMinSocKwh() {
        return minSocKwh;
    }
}
