public class ConcentricNumberSquarePattern {
    public static void pattern22(int n) {

        int size = 2 * n - 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                int minDist = Math.min(
                        Math.min(i, j),
                        Math.min(size - 1 - i, size - 1 - j));

                System.out.print((n - minDist) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int N=4;
        pattern22(N);
    }
}
