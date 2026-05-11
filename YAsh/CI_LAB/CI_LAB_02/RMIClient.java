import java.rmi.Naming;
import java.util.*;

public class RMIClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String str1 = scanner.nextLine();   
        System.out.print("Enter second string: ");
        String str2 = scanner.nextLine();
        try {
            ConcatInterface stub = (ConcatInterface)
                    Naming.lookup("rmi://localhost/ConcatService");


            String result = stub.concatenate(str1, str2);

            System.out.println("Result: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}