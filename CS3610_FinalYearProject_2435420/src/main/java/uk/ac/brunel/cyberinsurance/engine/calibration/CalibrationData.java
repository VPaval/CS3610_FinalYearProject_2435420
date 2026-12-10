package uk.ac.brunel.cyberinsurance.engine.calibration;

public class CalibrationData {
    public static final double MICRO_PREVALENCE = 0.0134; //1.34%
    public static final double SMALL_PREVALENCE = 0.0168; //1.68%
    public static final double MEDIUM_PREVALENCE = 0.0313; //3.13%


    // used to convert prevelance to lambda, following -ln(1 - p)
    public static double getLambda(double prevalence) {
        return -Math.log(1 - prevalence);
}
}
