public class Prima1SampaiN {
    public static void main(String[] args) {
        int N = 50;
        System.out.print("Prima 1-" + N + ": ");
        for (int i = 2; i <= N; i++) {
            boolean prima = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(i + " ");
            }
        }
    }
}
