public class DecreasingNumberTriangle {
    public static void pattern7(int n) {

        for (int i = 0; i < n; i++) {
            // for space
            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }
            // for **
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 4;
        pattern7(N);
    }
}
