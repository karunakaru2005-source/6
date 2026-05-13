package org.example;



import java.util.Scanner;

public class hi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();
        System.out.print("Enter b: ");
        double b = input.nextDouble();
        System.out.print("Enter c: ");
        double c = input.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.format("Roots are real and distinct: %.2f and %.2f", r1, r2);
        } else if (d == 0) {
            double r1 = -b / (2 * a);
            System.out.format("Root is real and equal: %.2f", r1);
        } else {
            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-d) / (2 * a);
            System.out.format("Roots are complex: %.2f + %.2fi and %.2f - %.2fi",
                    realPart, imaginaryPart, realPart, imaginaryPart);
        }
        input.close();
    }
}
