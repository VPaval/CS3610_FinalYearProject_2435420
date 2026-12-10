package uk.ac.brunel.cyberinsurance;

import uk.ac.brunel.cyberinsurance.engine.CalibrationData;
import uk.ac.brunel.cyberinsurance.engine.PoissonModel;


public class Main {

    public static void main(String[] args){
        System.out.println("Cyber Risk Simulation");
        double smallPrevalence = CalibrationData.SMALL_PREVALENCE; // 1.68% 

        PoissonModel smallBusinessModel = new PoissonModel(smallPrevalence, 42L);

        int totalIncidents = 0;
        int yearsWithoutIncidents = 0;
        int trials = 10000; // simulating x years

        for (int i = 0; i < trials; i++){
            int incidents = smallBusinessModel.simulateOneYear();
            totalIncidents += incidents;

            if (incidents == 0){
                yearsWithoutIncidents++;
            }
        }

        double averageIncidents = (double) totalIncidents / trials;
        double probabilityOfAtLeastOneIncident = 1 - ((double) yearsWithoutIncidents / trials);
        
        System.out.println("Average number of incidents per year: " + averageIncidents);
        System.out.println("Probability of at least one incident in a year: " + probabilityOfAtLeastOneIncident);
        System.out.println("Simulated for " + trials + " years.");
        System.out.println("Simulated Probability of >=1 Incidents: " + probabilityOfAtLeastOneIncident);
    } 

    
}
