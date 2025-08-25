import java.util.ArrayList;
import java.util.Scanner;

public class TempTracker {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        ArrayList<String> dayNames = new ArrayList<>();
        ArrayList<Double> dayValues = new ArrayList<>();

        // Static list of days
        String[] labels = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // Collect inputs
        for (String label : labels) {
            System.out.print("Provide the average temp for " + label + ": ");
            double reading = console.nextDouble();
            dayNames.add(label);
            dayValues.add(reading);
        }

        console.nextLine(); // cleanup

        // Main query loop
        while (true) {
            System.out.print("\nAsk for a specific day, type 'week' for all results, or 'quit' to stop: ");
            String entry = console.nextLine().trim();

            if (entry.equalsIgnoreCase("quit")) {
                System.out.println("Session closed.");
                break;
            } else if (entry.equalsIgnoreCase("week")) {
                double sum = 0;
                System.out.println("\n--- Complete Weekly Report ---");
                for (int i = 0; i < dayNames.size(); i++) {
                    System.out.println(dayNames.get(i) + " → " + dayValues.get(i) + "°");
                    sum += dayValues.get(i);
                }
                double mean = sum / dayValues.size();
                System.out.printf("Overall weekly mean: %.2f°\n", mean);
            } else {
                // Normalize case
                String cleaned = entry.substring(0,1).toUpperCase() + entry.substring(1).toLowerCase();
                int idx = dayNames.indexOf(cleaned);

                if (idx != -1) {
                    System.out.println(dayNames.get(idx) + " → " + dayValues.get(idx) + "°");
                } else {
                    System.out.println("Input not valid, please retry.");
                }
            }
        }
        console.close();
    }
}
