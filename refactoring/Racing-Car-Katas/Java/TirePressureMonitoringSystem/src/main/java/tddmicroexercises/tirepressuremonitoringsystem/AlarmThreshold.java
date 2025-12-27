package tddmicroexercises.tirepressuremonitoringsystem;

public class AlarmThreshold {

    private final double lowThreshold;
    private final double highThreshold;

    public AlarmThreshold(double lowThreshold, double highThreshold) {
        assert (lowThreshold <= highThreshold) : "lowThreshold should be less than or equal to highThreshold";
        this.lowThreshold = lowThreshold;
        this.highThreshold = highThreshold;
    }

    public boolean isOutsideThresholdLimits(double value) {
        return value < lowThreshold || value > highThreshold;
    }
}
