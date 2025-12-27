package tddmicroexercises.tirepressuremonitoringsystem;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AlarmTest {

    @Test
    public void shouldInitiallyBeOff() {
        Alarm alarm = new Alarm(null);

        assertFalse(alarm.isAlarmOn());
    }

    @Test
    public void check_shouldTurnOnAlarmWhenPressureValueIsMoreThanUpperThreshold() {
        ConstantPressureSensor sensor = new ConstantPressureSensor(22);
        Alarm alarm = new Alarm(sensor);

        alarm.check();

        assertTrue(alarm.isAlarmOn());
    }

    @Test
    public void check_shouldTurnOnAlarmWhenPressureValueIsLessThanLowerThreshold() {
        ConstantPressureSensor sensor = new ConstantPressureSensor(15);
        Alarm alarm = new Alarm(sensor);

        alarm.check();

        assertTrue(alarm.isAlarmOn());
    }

    @Test
    public void check_shouldNotTurnOnAlarmWhenPressureValueIsUnderThreshold() {
        ConstantPressureSensor sensor = new ConstantPressureSensor(18);
        Alarm alarm = new Alarm(sensor);

        alarm.check();

        assertFalse(alarm.isAlarmOn());
    }

    private static class ConstantPressureSensor implements Sensor {

        private final double sensorValue;

        public ConstantPressureSensor(double sensorValue) {
            this.sensorValue = sensorValue;
        }

        @Override
        public double popNextPressurePsiValue() {
            return sensorValue;
        }
    }
}
