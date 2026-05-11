

import java.rmi.*;

public interface ConcatInterface extends Remote {
    String concatenate(String str1, String str2) throws RemoteException;
}