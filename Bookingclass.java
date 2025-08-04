
package bookingclass;

import java.util.Scanner;


public class Bookingclass {

    Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
     
          Scanner input = new Scanner(System.in); // Initialize Scanner object
        int[][] seats = new int[5][6];
        int totalPaid = 0;

        while (true) {
            System.out.println("Current Seating Arrangement");
            displaySeats(seats);  // Static method call

            System.out.print("Enter row number (1-5), or 0 to end: ");
            int row = input.nextInt();  // Use input.nextInt()

            if (row == 0) {
                System.out.println("Booking ended.");
                break;
            }

            System.out.print("Enter seat number (1-6): ");
            int seat = input.nextInt();  // Use input.nextInt()

            if (row < 1 || row > 5 || seat < 1 || seat > 6) {
                System.out.println("Invalid row or seat number.");
                continue;
            }

            if (seats[row - 1][seat - 1] == 1) {
                System.out.println("Seat already taken.");
            } else {
                seats[row - 1][seat - 1] = 1; 
                int price = getPrice(row);  // Static method call
                totalPaid += price;
                System.out.println("Seat booked! Ticket price: R" + price);
            }
        }

        System.out.println("Final Seating Layout");
        displaySeats(seats);  // Static method call
        System.out.println("Total amount paid: R" + totalPaid);
        input.close();  // Don't forget to close the scanner at the end
    }

    public static void displaySeats(int[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");  // 0 = available, 1 = booked
            }
            System.out.println();
        }
    }

    public static int getPrice(int row) {
        if (row == 1 || row == 2) return 100;
        else if (row == 3 || row == 4) return 80;
        else return 60;
    }
    
    
}
