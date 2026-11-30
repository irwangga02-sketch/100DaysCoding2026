public class Main {

    // (String nama) ini namanya PARAMETER
    static void sapa(String nama) {
        System.out.println("Halo " + nama);
    }

    // (int a, int b) ini 2 PARAMETER
    static int kali(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        // "Budi" dan "Ani" ini namanya ARGUMEN
        sapa("Budi");
        sapa("Ani");

        int hasil = kali(4, 5);
        System.out.println(hasil);
    }
}
