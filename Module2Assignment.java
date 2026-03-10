import java.util.Scanner;

public class Module2Assignment {

    // Single Scanner for the entire program
    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {

        problem1();
        problem2();
        problem3();
        problem4();
    }

    // Mini Problem 1
    public static void problem1() {
        System.out.print("Enter a number: ");
        int num = keyboard.nextInt();

        System.out.println("You entered: " + num);
    }

    // Mini Problem 2
    public static void problem2() {
        System.out.print("Enter two numbers: ");
        int a = keyboard.nextInt();
        int b = keyboard.nextInt();

        int sum = a + b;
        System.out.println("Sum = " + sum);
    }

    // Mini Problem 3
    public static void problem3() {
        System.out.print("Enter a number to square: ");
        double num = keyboard.nextDouble();

        double result = Math.pow(num, 2);
        System.out.println("Square = " + result);
    }

    // Mini Problem 4
    public static void problem4() {
        System.out.print("Enter a number: ");
        double num = keyboard.nextDouble();

        double root = Math.sqrt(num);
        System.out.println("Square root = " + root);
    }
}