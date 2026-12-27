public class IncreasingAlphabetTriangle {
    public static void pattern14(int n){
        char ch = 'A';

        for(int i = 0;i<n;i++){
            for(int j = 0 ;j<i+1;j++){
                System.out.print((char)(ch+j)+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 5;
        pattern14(N);
    }
}
