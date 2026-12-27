public class PalindromicAlphabetPyramid {
    public static void pattern17(int n){
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n-i-1;j++){
                System.out.print("  ");
            }

            char ch = 'A';

            int brk = (2*i+1)/2;

            for(int j = 1; j<=2*i+1;j++){
                System.out.print(ch+" ");

                if (j <= brk) {
                    ch++;
                } else {
                    ch--;
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 5;
        pattern17(N);
    }
}
