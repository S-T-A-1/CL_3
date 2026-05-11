import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            StringService obj = new StringServiceImpl();

            Registry registry = LocateRegistry.getRegistry();

            registry.rebind("StringService", obj);

            System.out.println("Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}