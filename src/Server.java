import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            QuadraticSolver solver = new QuadraticSolverImpl();
            
            Registry registry = LocateRegistry.createRegistry(1098);
            
            registry.rebind("QuadraticSolver", solver);
            
            System.out.println("Server ready!");
        } catch (Exception e) {
            System.err.println("Server-side error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
