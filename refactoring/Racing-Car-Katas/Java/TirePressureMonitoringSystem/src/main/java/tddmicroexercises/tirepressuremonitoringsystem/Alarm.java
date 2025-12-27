package tddmicroexercises.tirepressuremonitoringsystem;

public class Alarm {
    private static final AlarmThreshold alarmThreshold = new AlarmThreshold(17, 21);

    protected boolean alarmOn = false;

    protected Sensor sensor;

    public Alarm(Sensor sensor) {
        this.sensor = sensor;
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
