import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    static void generateBinary(String current, int n, boolean print) {
        calls++;
        if (current.length() == n) {
            if (print) {
                System.out.print(current + " ");
            }
            return;
        }
        generateBinary(current + "0", n, print);
        generateBinary(current + "1", n, print);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Assignment 1: Recursion - Task 7 (v = 1: binary strings)");
        System.out.print("n = ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        calls = 0;
        generateBinary("", n, true);
        System.out.println("\nTotal strings: " + (1L << n) + " (calls: " + calls + ")");

        System.out.println("\nCalls for three different inputs:");
        int[] tests = {3, 4, 5};
        for (int testN : tests) {
            calls = 0;
            generateBinary("", testN, false);
            System.out.println("n = " + testN + " -> strings: " + (1L << testN) + ", calls: " + calls);
        }
    }
}
