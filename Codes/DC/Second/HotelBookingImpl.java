import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;
import java.util.*;

public class HotelBookingImpl extends UnicastRemoteObject implements HotelBooking {
    Set<String> bookings = new HashSet<>();

    public HotelBookingImpl() throws RemoteException {}

    public String bookRoom(String n) {
        return bookings.add(n) ? "Successfully Booked: " + n : "Error: " + n + " already has a booking.";
    }

    public String cancelBooking(String n) {
        return bookings.remove(n) ? "Cancelled booking for: " + n : "Error: No booking found for " + n;
    }

    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099);
        Naming.rebind("HotelService", new HotelBookingImpl());
        System.out.println("Server is running...");
    }
}