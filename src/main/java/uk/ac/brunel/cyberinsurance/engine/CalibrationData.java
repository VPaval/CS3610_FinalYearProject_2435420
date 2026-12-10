package uk.ac.brunel.cyberinsurance.engine;
public class CalibrationData {
    //  DSIT 2025/26 Prevalence Rates via Table 28
    public static final double MICRO_PREVALENCE = 0.0134;  // 1.34%
    public static final double SMALL_PREVALENCE = 0.0168;  // 1.68%
    public static final double MEDIUM_PREVALENCE = 0.0311; // 3.11%


    // using lambda = -ln(1 - p) which converts prevalence (p) to Poisson rate (lambda)
    public static double getLambda(double prevalence) {
        return -Math.log(1 - prevalence);
    }
}