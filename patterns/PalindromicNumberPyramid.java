public class PalindromicNumberPyramid {
    public static void pattern13(int n){
        int count = 1;
        for(int i = 0 ; i<n;i++){
            
            for(int j = 0 ; j<i+1;j++){
                
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 4;
        pattern13(N);
    }
}
