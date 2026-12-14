import java.util.Scanner;

public class Main {

    static int calls = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Assignment 1: Recursion");
        System.out.println("1 - sum of digits, 2 - max of array, 0 - exit");
        System.out.print("> ");
        int choice = sc.nextInt();
        if (choice == 1) {
            task1();
        } else if (choice == 2) {
            task2();
        }
    }

    static void task1() {
        System.out.print("n = ");
        int n = sc.nextInt();
        System.out.print("b = ");
        int b = sc.nextInt();
        if (b < 2) {
            System.out.println("Base must be at least 2");
            return;
        }
        calls = 0;
        int result = sumDigits(Math.abs(n), b);
        System.out.println("sum = " + result + " (calls: " + calls + ")");
    }

    static int sumDigits(int n, int b) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return n % b + sumDigits(n / b, b);
    }

    static void task2() {
        System.out.print("how many numbers? ");
        int size = sc.nextInt();
        if (size < 1) {
            System.out.println("The array must have at least one number");
            return;
        }
        int[] a = new int[size];
        System.out.println("enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }
        calls = 0;
        int result = largest(a, 0);
        System.out.println("max = " + result + " (calls: " + calls + ")");
    }

    static int largest(int[] a, int i) {
        calls++;
        if (i == a.length - 1) {
            return a[i];
        }
        return Math.max(a[i], largest(a, i + 1));
    }
}