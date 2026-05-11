import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        HotelBooking stub = (HotelBooking) Naming.lookup("rmi://localhost/HotelService");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Hotel Menu ---");
            System.out.println("1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            
            String choice = sc.nextLine();

            if (choice.equals("3")) break;

            System.out.print("Enter Guest Name: ");
            String name = sc.nextLine();

            if (choice.equals("1")) {
                System.out.println(stub.bookRoom(name));
            } else if (choice.equals("2")) {
                System.out.println(stub.cancelBooking(name));
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}