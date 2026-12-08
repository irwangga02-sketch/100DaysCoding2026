
import java.util.Scanner;
public class FibonacciRekursif {
    // Method rekursif
    static int fibonacci(int n) {
        if (n == 1) {
            return 0;
        } else if (n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();
        System.out.println("Deretan Fibonacci:");
        for (int i = 1; i <= N; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
