package tddmicroexercises.tirepressuremonitoringsystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlarmThresholdTest {
    @Test
    void initialisation_shouldFailWhenLowThresholdIsMoreThanHighThreshold() {
        assertThrows(AssertionError.class, () -> new AlarmThreshold(25, 20));
    }

    @Test
    void initialisation_shouldNotFailWhenLowThresholdIsLessThanHighThreshold() {
        assertDoesNotThrow(() -> new AlarmThreshold(12, 20));
    }

    @Test
    void initialisation_shouldNotFailWhenLowThresholdEqualToHighThreshold() {
        assertDoesNotThrow(() -> new AlarmThreshold(20, 20));
    }

    @Test
    void isOutsideThresholdLimits_shouldReturnTrueWhenValueIsLessThanLowerThreshold() {
        AlarmThreshold alarmThreshold = new AlarmThreshold(12, 20);

        boolean result = alarmThreshold.isOutsideThresholdLimits(10);

        assertTrue(result);
    }

    @Test
    void isOutsideThresholdLimits_shouldReturnTrueWhenValueIsMoreThanHigherThreshold() {
        AlarmThreshold alarmThreshold = new AlarmThreshold(12, 20);

        boolean result = alarmThreshold.isOutsideThresholdLimits(32);

        assertTrue(result);
    }

    @Test
    void isOutsideThresholdLimits_shouldReturnFalseWhenValueIsBetweenThreshold() {
        AlarmThreshold alarmThreshold = new AlarmThreshold(12, 20);

        boolean result = alarmThreshold.isOutsideThresholdLimits(18);

        assertFalse(result);
    }
}