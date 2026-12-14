import java.util.Scanner;

public class Task3 {
    static final int X = 441;

    static long linearCalls = 0;
    static long fastCalls = 0;

    static long powerLinear(long a, long n, long m) {
        linearCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long base = (a % m + m) % m;
        return (base * powerLinear(a, n - 1, m)) % m;
    }

    static long powerFast(long a, long n, long m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powerFast(a, n / 2, m);
        long result = (half * half) % m;
        if (n % 2 != 0) {
            long base = (a % m + m) % m;
            result = (result * base) % m;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Assignment 1: Recursion - Task 3");
        System.out.print("a = ");
        long a = sc.nextLong();
        System.out.print("n = ");
        long n = sc.nextLong();
        System.out.print("m = ");
        long m = sc.nextLong();

        if (m <= 0) {
            System.out.println("Error: m must be positive.");
            return;
        }
        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        linearCalls = 0;
        long res1 = powerLinear(a, n, m);
        System.out.println("a * a^(n-1) = " + res1 + " (calls: " + linearCalls + ")");

        fastCalls = 0;
        long res2 = powerFast(a, n, m);
        System.out.println("(a^(n/2))^2 = " + res2 + " (calls: " + fastCalls + ")");

        fastCalls = 0;
        long resX = powerFast(3, X, 1000);
        System.out.println("\n3^" + X + " mod 1000 = " + resX + " (calls: " + fastCalls + ")");

        System.out.println("\ncalls for a = 3, m = 1000:");
        System.out.printf("%6s %13s %15s%n", "n", "a*a^(n-1)", "(a^(n/2))^2");
        int[] tests = {10, 100, 1000};
        for (int testN : tests) {
            linearCalls = 0;
            powerLinear(3, testN, 1000);
            fastCalls = 0;
            powerFast(3, testN, 1000);
            System.out.printf("%6d %13d %15d%n", testN, linearCalls, fastCalls);
        }

        System.out.println("\nfirst function with n = 1 000 000:");
        try {
            linearCalls = 0;
            powerLinear(3, 1000000, 1000);
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError - call stack limit exceeded.");
        }
    }
}