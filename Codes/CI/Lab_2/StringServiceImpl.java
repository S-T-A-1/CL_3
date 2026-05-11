import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class StringServiceImpl extends UnicastRemoteObject implements StringService {

    public StringServiceImpl() throws RemoteException {
        super();
    }

    public String concatenate(String s1, String s2) throws RemoteException {
        return s1 + s2;
    }
}