public class Main {
    public static void main(String[] args) {
        double a = 3.2;
        double b = 3.7;
        double c = 3.5;

        System.out.println(Math.ceil(a));  // 4.0
        System.out.println(Math.floor(b)); // 3.0
        System.out.println(Math.round(c)); // 4

        System.out.println(Math.ceil(b));  // 4.0
        System.out.println(Math.floor(a)); // 3.0
        System.out.println(Math.round(a)); // 3
    }
}
