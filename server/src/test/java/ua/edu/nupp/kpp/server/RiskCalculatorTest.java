package ua.edu.nupp.kpp.server;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RiskCalculatorTest {

    @Test
    void calculatesFactor1WithinBounds() {
        double f1 = RiskCalculator.factor1(38.0, 25.0);
        assertEquals(52.0, f1, 0.001);
    }

    @Test
    void clampsFactor1AtMaxHundred() {
        double f1 = RiskCalculator.factor1(500.0, 25.0);
        assertEquals(100.0, f1, 0.001);
    }

    @Test
    void calculatesWeightedRiskIndex() {
        double risk = RiskCalculator.calculate(52.0, 60.0, 70.0);
        assertEquals(59.30, risk, 0.001);
    }

    @Test
    void throwsOnInvalidLimit() {
        assertThrows(IllegalArgumentException.class, () -> RiskCalculator.factor1(10.0, 0.0));
    }
}
