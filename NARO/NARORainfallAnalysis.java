import java.util.Random;

public class NARORainfallAnalysis {
    public static void main(String[] args) {

        // Array to store daily rainfall values
        double[] dailyRainfall = new double[5];

        // Variable to store total rainfall
        double totalRainfall = 0;

         // Variable to count wet days
        int wetDays = 0;

        // Generate 30 random readings between 0 and 60 mm 
        for (int i = 0; i < dailyRainfall.length; i++) {

            dailyRainfall[i] = Math.random() * 60; 

            // Add each day's rainfall to the total
            totalRainfall += dailyRainfall[i];
            
            // Count "wet days" (rainfall > 30 mm) 
            if (dailyRainfall[i] > 30) {
                wetDays++;
            }
        }

        // Compute and display total and average 
        double averageRainfall = totalRainfall / dailyRainfall.length;
        
        // Display the results
        System.out.printf("Total Monthly Rainfall: %.2f mm\n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm\n", averageRainfall);
        System.out.println("Number of Wet Days: " + wetDays);

        // Classify the month using if-else-if structure 
        if (totalRainfall <= 300) {
            System.out.println("Monthly Classification: Dry");
        } else if (totalRainfall < 600) {
            System.out.println("Monthly Classification: Normal");
        } else {
            System.out.println("Monthly Classification: Flood-risk");
        }
    }
}