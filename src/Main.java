import java.util.Scanner;

public class Main {

    static int calls = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Task 1: sum of digits of n in base b");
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
}