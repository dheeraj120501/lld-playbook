package tddmicroexercises.tirepressuremonitoringsystem;

public class Alarm {
    private final Sensor sensor;
    private final AlarmThreshold alarmThreshold;
    private boolean alarmOn = false;

    public Alarm(Sensor sensor, AlarmThreshold alarmThreshold) {
        this.sensor = sensor;
        this.alarmThreshold = alarmThreshold;
    }

    public void check() {
        double psiPressureValue = sensor.popNextPressurePsiValue();

        if (alarmThreshold.isOutsideThresholdLimits(psiPressureValue)) {
            alarmOn = true;
        }
    }

    public boolean isAlarmOn() {
        return alarmOn;
    }
}
