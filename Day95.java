import java.util.Scanner;
public class tugas4 {
    // Method Non-Void = ada return-nya
    public static int tambah(int a, int b) {
        return a + b;
    }
    public static int kurang(int a, int b) {
        return a - b;
    }
    public static int kali(int a, int b) {
        return a * b;
    }
    public static double bagi(double a, double b) {
        return a / b;
    }
    public static void main(String[] args) {
      Scanner s = new Scanner(System.in);
      int a = s.nextInt();
      int b = s.nextInt();
        System.out.println("Tambah\t: " + tambah(a, b));
        System.out.println("Kurang\t: " + kurang(a, b));
        System.out.println("Kali\t: " + kali(a, b));
        System.out.println("Bagi\t: " + bagi(a , b));
    }
}
    
