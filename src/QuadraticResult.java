import java.io.Serializable;

public class QuadraticResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numberOfRoots;
    private double root1;
    private double root2;

    public QuadraticResult(int numberOfRoots, double root1, double root2) {
        this.numberOfRoots = numberOfRoots;
        this.root1 = root1;
        this.root2 = root2;
    }

    public int getNumberOfRoots() {
        return numberOfRoots;
    }

    public double getRoot1() {
        return root1;
    }

    public double getRoot2() {
        return root2;
    }

    @Override
    public String toString() {
        if (numberOfRoots == 0) {
            return "The equation has no solution.";
        } else if (numberOfRoots == 1) {
            return "The equation has one solution: x =" + root1;
        } else {
            return "The equation has two solutions: x1 =" + root1 + ", x2 = " + root2;
        }
    }
}
