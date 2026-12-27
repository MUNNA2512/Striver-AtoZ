public class IncreasingRepeatedAlphabetTriangle {
    public static void pattern16(int n){
        char ch = 'A';

        for(int i = 0;i<n;i++){
            for(int j = 0 ;j<i+1;j++){
                System.out.print((char)(ch+i)+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 5;
        pattern16(N);
    }
}
