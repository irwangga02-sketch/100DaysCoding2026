import java.util.Scanner;
public class Main {
    public static int faktorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * faktorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();
        System.out.println(angka + "! = " + faktorial(angka));
    }
}
