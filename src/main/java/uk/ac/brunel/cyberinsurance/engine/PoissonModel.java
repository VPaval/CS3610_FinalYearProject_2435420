package uk.ac.brunel.cyberinsurance.engine;


import org.apache.commons.rng.UniformRandomProvider;
import org.apache.commons.rng.sampling.distribution.PoissonSampler;
import org.apache.commons.rng.simple.RandomSource;
public class PoissonModel {

    private final PoissonSampler sampler;

    public PoissonModel(double prevalance, long seed){
        double lambda = CalibrationData.getLambda(prevalance); 
        UniformRandomProvider rng = RandomSource.create(RandomSource.MT, seed);
        this.sampler = new PoissonSampler(rng, lambda);
    }

    public int simulateOneYear(){
        return sampler.sample();
    }
    
}
