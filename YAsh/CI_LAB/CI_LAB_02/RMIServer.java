import java.rmi.Naming;

public class RMIServer {
    public static void main(String[] args) {
        try {
            ConcatImpl obj = new ConcatImpl();

            Naming.rebind("rmi://localhost/ConcatService", obj);

            System.out.println("Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}