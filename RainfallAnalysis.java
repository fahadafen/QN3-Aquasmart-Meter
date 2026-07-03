import java.util.Random;

public class RainfallAnalysis {

    public static void main(String[] args) {

        Random random = new Random();

        // Array to store 30 days of rainfall
        int[] rainfall = new int[30];

        int total = 0;
        int wetDays = 0;
        double average;

        // (i) Generate 30 random rainfall readings (0–60 mm)
        System.out.println("Daily Rainfall Readings:");

        for (int i = 0; i < rainfall.length; i++) {
            rainfall[i] = random.nextInt(61); // Generates 0 to 60
            System.out.println("Day " + (i + 1) + ": " + rainfall[i] + " mm");

            total += rainfall[i];

            // Count wet days
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }

        // (ii) Compute average rainfall
        average = (double) total / rainfall.length;

        // Display results
        System.out.println("\nMonthly Rainfall Report");
        System.out.println("-----------------------");
        System.out.println("Total Rainfall: " + total + " mm");
        System.out.printf("Average Rainfall: %.2f mm%n", average);
        System.out.println("Wet Days (>30 mm): " + wetDays);

        // (iv) Classify the month
        if (total <= 300) {
            System.out.println("Classification: Dry");
        } else if (total < 600) {
            System.out.println("Classification: Normal");
        } else {
            System.out.println("Classification: Flood-risk");
        }
    }
}