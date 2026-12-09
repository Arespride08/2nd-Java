

import java.util.Scanner;

public class SetBCinema {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] seats = new int[4][5];

        int occupied = 0;
        int available = 0;

        int[] rowOccupied = new int[4];

        System.out.println("Enter seat status:");
        System.out.println("0 = Available, 1 = Occupied");

        // User inputs seat status
        for (int i = 0; i < 4; i++) {
            System.out.println("Row " + (i + 1) + ":");

            for (int j = 0; j < 5; j++) {
                seats[i][j] = sc.nextInt();

                if (seats[i][j] == 1) {
                    occupied++;
                    rowOccupied[i]++;
                } else {
                    available++;
                }
            }
        }

        // Loop to display seating arrangement in cinema
        System.out.println("\nCINEMA SEATING ARRANGEMENT");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }

        // Finding the row with most occupied seats
        int highestRow = 0;

        for (int i = 1; i < 4; i++) {
            if (rowOccupied[i] > rowOccupied[highestRow]) {
                highestRow = i;
            }
        }

        // Displaying the results
        System.out.println("\nTotal Occupied Seats: " + occupied);
        System.out.println("Total Available Seats: " + available);

        System.out.println("\nRow with Most Occupied Seats: Row "
                + (highestRow + 1));

        System.out.println("Occupied Seats in Row "
                + (highestRow + 1) + ": " + rowOccupied[highestRow]);

        sc.close();
    }
}
