package uk.ac.brunel.cyberinsurance.engine;
public record  CalibrationData (
    String sizeBand,
    double prevalence, //probability of at least one breach 
    double zeroInflationProbability, // probability of incident being a £0 loss
    double lognormalMu, //mean of log-transformed typical losses
    double lognormalSigma, // standard deviation of long transformed typical losses 
    double paretoThreshold, // threshold where tail begins 
    double paretoShape, //shape parameters 
    double policyLimit // policy limit - maximum per occurrence payout
) {


    // using data sourced from DSIT Cyber Security Breaches Survey 2025/2026
    // .xlsx will also be attached in related commit 
    



public CalibrationData {
    if (prevalence <= 0 || prevalence >= 1) throw new IllegalArgumentException("Prevalence between 0 and 1");
    if (zeroInflationProbability < 0 || zeroInflationProbability >= 1) throw new IllegalArgumentException("zero inflation probability must be between 0 and 1");
    if (paretoThreshold <= 0) throw new IllegalArgumentException("Pareto threshold must be positive");
    if (lognormalSigma <= 0) throw new IllegalArgumentException("lognormal sigma must be positive");
    if (paretoShape <= 0) throw new IllegalArgumentException("pareto shape must be positive");
    if (policyLimit <= paretoThreshold) throw new IllegalArgumentException("Policy limit greater than pareto threshold");
    }

//90th percentile z-score 
public static final double Z_90 = 1.28155; 
// lambda = -ln(1 - p) 
public double calculatePoissonLambda(){
    return -Math.log(1.0-prevalence);
}
// sigma = (ln(u) - ln(median)) / z_90
public static double calculateSigma(double median, double p90){
    return (Math.log(p90) - Math.log(median)) / Z_90;
}

// 90th percentile implied by lognormal mu & sigma
// exp(mu + sigma * z_90) should equal paretoThreshold
public double assumedLognormalP90(){
    return Math.exp(lognormalMu + lognormalSigma * Z_90);
}


public static CalibrationData microAndSmallProxy(){
    double median = 560.0;
    double p90 = 10000.0;
    return new CalibrationData(
        "Micro, Small", // size of org
        0.44, // 44% prevalence  (table 28 pooled - micro 41.7%, small 46.3% )
        0.60, // assuming this, will be explained in commit 
        Math.log(median), // mu = 6.33 (table 47, outcome median)
        calculateSigma(median, p90),  // sigma = 2.25, (derived from 90th percentile of £10,000)
        p90, // u = 10,000 (table 47, 90th percentile)
        1.5, //alpha = 1.5 (heavy tail, finite mean)
        1000000.0 //£1m policy limit to bound variance
    );
}


public static CalibrationData mediumProxy(){
    double median= 570.0;
    double p90 = 83600.0;
    return new CalibrationData(
    "Medium", //size of org
    0.648, // 64.8% prevalence (table 28)
    0.375,  //37.5% zero inflation (assumped within table 47 bounds, >=25%, <50%)
    Math.log(median), // mu = 6.35 (table 47, outcome median)
    calculateSigma(median, p90), // sigma = 3.89 (derived from median £570, 90th percentile £83600, n=47)
    p90, // u = £83,600 (table 47, 90th percentile)
    1.2, // alpha = 1.2, (heavier tail for larger orgs)
    2500000 //£2.5m policy limit to bound variance
);
}
}