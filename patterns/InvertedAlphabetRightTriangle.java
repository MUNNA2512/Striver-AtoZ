public class InvertedAlphabetRightTriangle {

    public static void pattern18(int n) {
        for (int i = 0; i < n; i++) {
            int ch = 65 + (n - i - 1);
            for (int j = 0; j < i + 1; j++) {
                System.out.print((char) ch + " ");
                ch++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int N = 4;
        pattern18(N);
    }
}