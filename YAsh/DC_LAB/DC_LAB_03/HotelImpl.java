import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;

public class HotelImpl extends UnicastRemoteObject implements HotelInterface {

    private HashMap<String, Integer> bookings;
    private int roomNumber = 1;

    protected HotelImpl() throws RemoteException {
        bookings = new HashMap<>();
    }

    public synchronized String bookRoom(String guestName) throws RemoteException {
        if (bookings.containsKey(guestName)) {
            return "Guest already has a booking!";
        }

        bookings.put(guestName, roomNumber);
        return "Room booked successfully! Room No: " + (roomNumber++);
    }

    public synchronized String cancelBooking(String guestName) throws RemoteException {
        if (!bookings.containsKey(guestName)) {
            return "No booking found for " + guestName;
        }

        bookings.remove(guestName);
        return "Booking cancelled for " + guestName;
    }
}