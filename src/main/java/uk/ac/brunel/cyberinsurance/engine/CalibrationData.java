package uk.ac.brunel.cyberinsurance.engine;
public record  CalibrationData (
    String sizeBand,
    double prevalence, //probability of at least one breach 
    double zeroInflationProbability, // probability of a £0 loss
    double lognormalMu, //mean of log transformed typical losses
    double lognormalSigma, // standard deviation of long transformed typical losses 
    double paretoThreshold, // threshold where tail begins 
    double paretoShape, //shape parameters 
    double policyLimit // policy limit - maximum per occurence payout
) {

public CalibrationData {
    if (prevalence <= 0 || prevalence >= 1) throw IllegalArgumentException("Prevalence between 0 and 1");
    if (zeroInflationProbability < 0 || zeroInflationProbability >= 1) throw IllegalArgumentException("zero inflation probability must be between 0 and 1");
    if (paretoThreshold <= 0) throw new IllegalArgumentException("Pareto threshold must be positive");
    if (paretoShape <= 0) throw new IllegalArgumentException("pareto shape must be positive");
    if (policyLimit <= paretoThreshold) throw new IllegalArgumentException("Policy limit greater then pareto threshold");
    }
}