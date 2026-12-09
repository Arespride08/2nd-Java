
import java.util.Scanner;

public class SetARainfall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] rainfall = new int[3][4];

        int overallTotal = 0;

        // Letting user input rainfall measurements
        System.out.println("Enter rainfall measurements (in mm):");

        for (int i = 0; i < 3; i++) {
            System.out.println("Location " + (i + 1) + ":");

            for (int j = 0; j < 4; j++) {
                rainfall[i][j] = sc.nextInt();
            }
        }

        //Line 22-35 Displays rainfall table
        System.out.println("\nRAINFALL MONITORING REPORT");
        System.out.println("Location\tW1\tW2\tW3\tW4");

        for (int i = 0; i < 3; i++) {
            System.out.print("Location " + (i + 1) + "\t");

            for (int j = 0; j < 4; j++) {
                System.out.print(rainfall[i][j] + "\t");
            }

            System.out.println();
        }

        // Line 38-48 Calculates total rainfall per location
        System.out.println("\nTOTAL RAINFALL PER LOCATION");

        int highestLocation = 0;
        int highestLocationTotal = 0;

        for (int i = 0; i < 3; i++) {
            int locationTotal = 0;

            for (int j = 0; j < 4; j++) {
                locationTotal += rainfall[i][j];
            }

            overallTotal += locationTotal;

            System.out.println("Location " + (i + 1)
                    + ": " + locationTotal + " mm");

            if (i == 0 || locationTotal > highestLocationTotal) {
                highestLocationTotal = locationTotal;
                highestLocation = i;
            }
        }

        // Display location with highest rainfall
        System.out.println("\nLocation with Highest Rainfall: Location "
                + (highestLocation + 1));

        System.out.println("Total Rainfall: "
                + highestLocationTotal + " mm");

        // Determine week with highest rainfall
        int highestWeek = 0;
        int highestWeekTotal = 0;

        for (int j = 0; j < 4; j++) {
            int weekTotal = 0;

            for (int i = 0; i < 3; i++) {
                weekTotal += rainfall[i][j];
            }

            if (j == 0 || weekTotal > highestWeekTotal) {
                highestWeekTotal = weekTotal;
                highestWeek = j;
            }
        }

        System.out.println("\nWeek with Highest Rainfall: Week "
                + (highestWeek + 1));

        System.out.println("Total Rainfall: "
                + highestWeekTotal + " mm");

        System.out.println("\nOverall Rainfall: "
                + overallTotal + " mm");

        sc.close();
    }
}


