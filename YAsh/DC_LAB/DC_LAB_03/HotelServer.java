import java.rmi.Naming;

public class HotelServer {
    public static void main(String[] args) {
        try {
            HotelImpl obj = new HotelImpl();

            Naming.rebind("rmi://localhost:1099/HotelService", obj);

            System.out.println("Hotel Server is running...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}