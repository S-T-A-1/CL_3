import java.rmi.Naming;
import java.util.Scanner;

public class HotelClient {
    public static void main(String[] args) {
        try {
            HotelInterface obj = (HotelInterface) Naming.lookup("rmi://localhost:1099/HotelService");

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n1. Book Room");
                System.out.println("2. Cancel Booking");
                System.out.println("3. Exit");

                int choice = sc.nextInt();
                sc.nextLine();

                String name;
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter Guest Name: ");
                        name = sc.nextLine();
                        System.out.println(obj.bookRoom(name));
                        break;
                    case 2:
                        System.out.print("Enter Guest Name: ");
                        name = sc.nextLine();
                        System.out.println(obj.cancelBooking(name));
                        break;
                    case 3:
                        System.exit(0);
                }
            }

        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}