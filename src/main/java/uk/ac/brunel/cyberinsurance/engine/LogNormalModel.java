package uk.ac.brunel.cyberinsurance.engine;

import org.apache.commons.rng.UniformRandomProvider;
import org.apache.commons.rng.sampling.distribution.BoxMullerNormalizedGaussianSampler;
import org.apache.commons.rng.sampling.distribution.LogNormalSampler;
import org.apache.commons.rng.sampling.distribution.NormalizedGaussianSampler;
import org.apache.commons.rng.simple.RandomSource;



public class LogNormalModel {

    private final LogNormalSampler sampler;

    // according to DSIT data, a large portion of reported incidents cost £0.
    // will assume a 20% chance of zero loss for this simulation, which is a simplification of the real-world distribution of losses.
    // refer to the evidence-register.md entry 4
    private final double probabilityOfZeroLoss = 0.20;

    public LogNormalModel(double meanLog, double sdLog, long seed){
        UniformRandomProvider rng = RandomSource.create(RandomSource.MT, seed);
        NormalizedGaussianSampler gaussianSampler = BoxMullerNormalizedGaussianSampler.of(rng);
        this.sampler = new LogNormalSampler(gaussianSampler, meanLog, sdLog);
    }

    public double simulateOneIncident(){

        if (Math.random() < probabilityOfZeroLoss) {
            return 0.0;
        }
        return sampler.sample();
    }
    
}
