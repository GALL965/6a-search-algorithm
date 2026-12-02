package edu.usbi;

public class Main {
    public static void main(String[] args) {
        double[][] casos = {
            {0.20, 6},
            {0.45, 15},
            {0.495, 4}
        };

        for (int i = 0; i < casos.length; i++) {
            double p = casos[i][0];
            int dof = (int) casos[i][1];

            SimpsonSearch search = new SimpsonSearch(p, dof, 0.00001);
            double x = search.computeX();

            SimpsonIntegration simpson = new SimpsonIntegration(5000, 1e-9, dof, x);
            double integral = simpson.computeFinalValue();
            double errorAbs = Math.abs(integral - p);

            System.out.println("Caso " + (i + 1));
            System.out.printf("p: %.3f%n", p);
            System.out.printf("dof: %d%n", dof);
            System.out.printf("x: %.8f%n", x);
            System.out.printf("Integral de 0 a x: %.8f%n", integral);
            System.out.printf("Error absoluto: %.8f%n%n", errorAbs);
        }
    }
}
