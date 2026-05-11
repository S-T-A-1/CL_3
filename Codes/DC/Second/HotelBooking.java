import java.rmi.*;
public interface HotelBooking extends Remote {
    String bookRoom(String name) throws RemoteException;
    String cancelBooking(String name) throws RemoteException;
}