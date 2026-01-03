package airline.main;

import airline.services.DomesticFlight;
import airline.services.InternationalFlight;
import airline.services.Reservable;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Airline Reservation System =====");
        System.out.print("Enter Flight Type (Domestic/International): ");
        String type = sc.nextLine().trim();

        System.out.print("Enter Flight Number: ");
        String flightNumber = sc.nextLine().trim();

        Reservable flight = null;

        // Create object based on user choice
        if (type.equalsIgnoreCase("Domestic")) {
            flight = new DomesticFlight(flightNumber);
        } else if (type.equalsIgnoreCase("International")) {
            flight = new InternationalFlight(flightNumber);
        } else {
            System.out.println("Invalid flight type! Please enter Domestic or International.");
            sc.close();
            return;
        }

        System.out.println("Choose an action:");
        System.out.println("1. Book Seat");
        System.out.println("2. Cancel Seat");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                flight.bookSeat();
                break;
            case 2:
                flight.cancelSeat();
                break;
            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
