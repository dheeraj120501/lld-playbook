package tddmicroexercises.tirepressuremonitoringsystem;

public class Alarm {
    protected Sensor sensor;
    private final AlarmThreshold alarmThreshold;
    protected boolean alarmOn = false;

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
