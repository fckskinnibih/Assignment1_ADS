import java.util.Scanner;

public class Task4 {
    static long calls = 0;

    static long calcG(int n, long p, long q) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return calcG(n - 1, p, q) + calcG(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Assignment 1: Recursion - Task 4");
        System.out.print("p = ");
        long p = sc.nextLong();
        System.out.print("q = ");
        long q = sc.nextLong();
        System.out.print("n = ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        calls = 0;
        long ans = calcG(n, p, q);
        System.out.println("G(" + n + ") = " + ans + " (calls: " + calls + ")");

        calls = 0;
        long g20First = calcG(20, 0, 1);
        System.out.println("\nG(20) for p = 0, q = 1 -> " + g20First + " (calls: " + calls + ")");

        calls = 0;
        long g20Second = calcG(20, 2, 5);
        System.out.println("G(20) for p = 2, q = 5 -> " + g20Second + " (calls: " + calls + ")");

        System.out.println("\ncalls measured for n = 5, 10, 15, 20:");
        int[] tests = {5, 10, 15, 20};
        for (int testN : tests) {
            calls = 0;
            calcG(testN, 0, 1);
            System.out.println("n = " + testN + " -> " + calls + " calls");
        }
    }
}