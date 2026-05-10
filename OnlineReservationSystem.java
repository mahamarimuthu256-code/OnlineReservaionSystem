import java.util.Scanner;

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static String username = "admin";
    static String password = "1234";

    public static void main(String[] args) {

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        // Login
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful!\n");
            menu();
        } else {
            System.out.println("Invalid Login!");
        }
    }

    public static void menu() {
        while (true) {
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void reservation() {
        System.out.println("\n--- Reservation ---");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        System.out.print("Date: ");
        String date = sc.nextLine();

        System.out.println("\nReservation Successful!");
        System.out.println("PNR: 12345");
    }

    public static void cancellation() {
        System.out.println("\n--- Cancellation ---");

        System.out.print("Enter PNR Number: ");
        int pnr = sc.nextInt();

        System.out.println("Ticket Cancelled Successfully!");
    }
}
