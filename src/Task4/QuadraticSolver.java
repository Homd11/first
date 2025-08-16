package Task4;

import java.util.Scanner;
import java.util.function.*;
class QuadraticSolver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Quadratic Equation Solver ===");
        System.out.println("For equation ax² + bx + c = 0");

        Supplier<Double> getInput = () -> scanner.nextDouble();


        System.out.print("Enter coefficient a: ");
        double a = getInput.get();

        System.out.print("Enter coefficient b: ");
        double b = getInput.get();

        System.out.print("Enter coefficient c: ");
        double c = getInput.get();

        if (a == 0) {
            System.out.println("This is not a quadratic equation (a cannot be 0)");
            return;
        }

        Function<double[], Double> calculateDiscriminant = coefficients -> {
            double aCoeff = coefficients[0];
            double bCoeff = coefficients[1];
            double cCoeff = coefficients[2];
            return bCoeff * bCoeff - 4 * aCoeff * cCoeff;
        };

        UnaryOperator<double[]> calculateRoots = coefficients -> {
            double aCoeff = coefficients[0];
            double bCoeff = coefficients[1];
            double discriminant = coefficients[2];

            if (discriminant > 0) {
                double root1 = (-bCoeff + Math.sqrt(discriminant)) / (2 * aCoeff);
                double root2 = (-bCoeff - Math.sqrt(discriminant)) / (2 * aCoeff);
                return new double[]{root1, root2};
            } else if (discriminant == 0) {
                double root = -bCoeff / (2 * aCoeff);
                return new double[]{root};
            } else {
                return new double[]{};
            }
        };

        Consumer<double[]> displayResults = roots -> {
            if (roots.length == 2) {
                System.out.printf("Two real roots: x₁ = %.2f, x₂ = %.2f%n", roots[0], roots[1]);
            } else if (roots.length == 1) {
                System.out.printf("One real root: x = %.2f%n", roots[0]);
            } else {
                System.out.println("No real roots");
            }
        };

        double[] coefficients = {a, b, c};
        double discriminant = calculateDiscriminant.apply(coefficients);

        System.out.printf("Equation: %.2fx^2 + %.2fx + %.2f = 0 \n", a, b, c);

        double[] rootsInput = {a, b, discriminant};
        double[] roots = calculateRoots.apply(rootsInput);

        displayResults.accept(roots);

        scanner.close();
    }
}
