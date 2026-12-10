package uk.ac.brunel.cyberinsurance;

import uk.ac.brunel.cyberinsurance.engine.CalibrationData;
import uk.ac.brunel.cyberinsurance.engine.LogNormalModel;
import uk.ac.brunel.cyberinsurance.engine.PoissonModel;


public class Main {

    public static void main(String[] args){
        System.out.println("Cyber Risk Simulation");

        // frequency model (quantity of incidents per year)
        PoissonModel frequencyModel = new PoissonModel(CalibrationData.SMALL_PREVALENCE, 42L);

        // severity model (£ value)
        LogNormalModel severityModel = new LogNormalModel(
            CalibrationData.SEVERITY_MEAN_LOG, 
            CalibrationData.SEVERITY_SD_LOG, 42L);
        
        int totalIncidents = 0;
        int yearsWithoutIncidents = 0;

        int trials = 50000; // simulating x years - initially 10,000 but need larger sample size for an accurate average
        double totalLoss = 0;

        for (int i = 0; i < trials; i++){
            int incidents = frequencyModel.simulateOneYear();
            totalIncidents += incidents;

            if (incidents == 0){
                yearsWithoutIncidents++;
            }

            if (incidents > 0){
                for (int j = 0; j < incidents; j++){
                    double cost =  severityModel.simulateOneIncident();
                    totalLoss += cost;
                }
            }
        }

        double averageAnnualLoss = (totalLoss / trials);
        double averageIncidents = (double) totalIncidents / trials;
        double probabilityOfAtLeastOneIncident = 1 - ((double) yearsWithoutIncidents / trials);
        
        System.out.println("Average number of incidents per year: " + averageIncidents);
        System.out.println("Probability of at least one incident in a year: " + String.format("%.2f", probabilityOfAtLeastOneIncident));
        System.out.println("Simulated for " + trials + " years.");
        System.out.println("Simulated Probability of >=1 Incidents: " + String.format("%.2f", probabilityOfAtLeastOneIncident));
        System.out.println("Organisation Size - Small");
        System.out.println("Simulated Average annual loss £ " + String.format("%.2f",averageAnnualLoss ) );
    } 

    
}
