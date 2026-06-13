package main;

import java.util.Scanner;

public class HotelManagementMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== SMARTSTAY HOTEL MANAGEMENT =====");

            System.out.println("1. Add Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Add Customer");
            System.out.println("5. View Customers");
            System.out.println("6. Book Room");
            System.out.println("7. Check Out");
            System.out.println("8. Generate Bill");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:
                System.out.println("Add Room Module");
                break;

            case 2:
                System.out.println("View Rooms Module");
                break;

            case 3:
                System.out.println("Search Room Module");
                break;

            case 4:
                System.out.println("Add Customer Module");
                break;

            case 5:
                System.out.println("View Customer Module");
                break;

            case 6:
                System.out.println("Book Room Module");
                break;

            case 7:
                System.out.println("Check Out Module");
                break;

            case 8:
                System.out.println("Generate Bill Module");
                break;

            case 9:
                System.out.println("Thank You");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}