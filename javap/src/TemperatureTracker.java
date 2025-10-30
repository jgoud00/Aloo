import java.util.Scanner;


class TemperatureTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of weeks: ");
        int weeks = sc.nextInt();
        
        // 2D Array: rows = weeks, columns = days (0-6 for Monday-Sunday)
        double[][] temps = new double[weeks][7];
        
        System.out.println("Enter temperatures for each week (7 days):");
        for (int i = 0; i < weeks; i++) {
            System.out.println("\nWeek " + (i + 1) + ":");
            for (int j = 0; j < 7; j++) {
                System.out.print("Day " + (j + 1) + ": ");
                temps[i][j] = sc.nextDouble();
            }
        }
        
        double highest = temps[0][0], lowest = temps[0][0];
        int hotWeek = 0, hotDay = 0, coldWeek = 0, coldDay = 0;
        
        // Find highest and lowest temperatures
        for (int i = 0; i < weeks; i++) {
            for (int j = 0; j < 7; j++) {
                if (temps[i][j] > highest) {
                    highest = temps[i][j];
                    hotWeek = i;
                    hotDay = j;
                }
                if (temps[i][j] < lowest) {
                    lowest = temps[i][j];
                    coldWeek = i;
                    coldDay = j;
                }
            }
        }
        
        // Calculate averages
        double[] weekAvg = new double[weeks];
        double[] dayAvg = new double[7];
        
        for (int i = 0; i < weeks; i++) {
            double sum = 0;
            for (int j = 0; j < 7; j++) {
                sum += temps[i][j];
            }
            weekAvg[i] = sum / 7;
        }
        
        for (int j = 0; j < 7; j++) {
            double sum = 0;
            for (int i = 0; i < weeks; i++) {
                sum += temps[i][j];
            }
            dayAvg[j] = sum / weeks;
        }
        
        // Display results
        System.out.println("\n========== PROJECT 2: Temperature Tracker ==========");
        System.out.println("Weekly Averages:");
        for (int i = 0; i < weeks; i++) {
            System.out.printf("Week %d: %.2f°C%n", (i + 1), weekAvg[i]);
        }
        System.out.println("\nDaily Averages (across all weeks):");
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        for (int j = 0; j < 7; j++) {
            System.out.printf("%s: %.2f°C%n", days[j], dayAvg[j]);
        }
        System.out.printf("Hottest Day: Week %d, Day %d - %.2f°C%n", (hotWeek + 1), (hotDay + 1), highest);
        System.out.printf("Coldest Day: Week %d, Day %d - %.2f°C%n", (coldWeek + 1), (coldDay + 1), lowest);
        System.out.println();

        sc.close();
    }
}
