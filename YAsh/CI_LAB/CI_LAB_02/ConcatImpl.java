import java.rmi.*;
import java.rmi.server.*;

public class ConcatImpl extends UnicastRemoteObject implements ConcatInterface {

    protected ConcatImpl() throws RemoteException {
        super();
    }

    public String concatenate(String str1, String str2) throws RemoteException {
        return str1 + str2;
    }
}