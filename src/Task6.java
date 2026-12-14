import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;
    static long[] diskMoves;

    static void hanoi(int n, char from, char to, char via, boolean printMoves) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to, printMoves);
        moves++;
        if (diskMoves != null) {
            diskMoves[n]++;
        }
        if (printMoves) {
            System.out.println("disk " + n + ": " + from + " -> " + to);
        }
        hanoi(n - 1, via, to, from, printMoves);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Assignment 1: Recursion - Task 6");
        System.out.print("n = ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        calls = 0;
        moves = 0;
        diskMoves = null;
        hanoi(n, 'A', 'C', 'B', true);
        System.out.println("Moves for n = " + n + ": " + moves + " (calls: " + calls + ")");

        System.out.println("\nNumber of moves for n = 1..6:");
        for (int i = 1; i <= 6; i++) {
            calls = 0;
            moves = 0;
            hanoi(i, 'A', 'C', 'B', false);
            System.out.println("n = " + i + " -> " + moves + " moves");
        }

        calls = 0;
        moves = 0;
        diskMoves = new long[11];
        hanoi(10, 'A', 'C', 'B', false);
        System.out.println("\nDisk moves for n = 10:");
        for (int d = 1; d <= 10; d++) {
            System.out.println("disk " + d + " -> " + diskMoves[d] + " times");
        }
    }
}