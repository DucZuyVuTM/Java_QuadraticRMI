import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class QuadraticSolverImpl extends UnicastRemoteObject implements QuadraticSolver {
    protected QuadraticSolverImpl() throws RemoteException {
        super();
    }

    @Override
    public QuadraticResult solve(double a, double b, double c) throws RemoteException {
        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            return new QuadraticResult(0, 0, 0);
        } else if (delta == 0) {
            double root = -b / (2 * a);
            return new QuadraticResult(1, root, 0);
        } else {
            double sqrtDelta = Math.sqrt(delta);
            double root1 = (-b + sqrtDelta) / (2 * a);
            double root2 = (-b - sqrtDelta) / (2 * a);
            return new QuadraticResult(2, root1, root2);
        }
    }
}
