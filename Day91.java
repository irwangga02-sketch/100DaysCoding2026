public class Main {
    static int kali(int a, int b) {
        return a * b; // <- kembaliin hasil ke yang manggil
    }
    public static void main(String[] args) {
        int hasil = kali(4, 5);
        System.out.println(hasil); // 20
    }
}
