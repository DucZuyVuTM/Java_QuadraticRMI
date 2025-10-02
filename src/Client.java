import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import java.util.Scanner;

public class Client {   
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1098);
            
            QuadraticSolver solver = (QuadraticSolver) registry.lookup("QuadraticSolver");
            
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter a, b and c, press Enter between that 3 values: ");
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();
            double c = scanner.nextDouble();
            QuadraticResult result = solver.solve(a, b, c);
            
            System.out.println("Equation: " + a + "x^2 + " + b + "x + " + c + " = 0");
            System.out.println(result);
            scanner.close();
        } catch (Exception e) {
            System.err.println("Client-side error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
