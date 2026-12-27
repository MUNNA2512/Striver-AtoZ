public class ButterflyPattern {
    public static void pattern19(int n){

        for(int i = 0 ; i<n;i++){
            for(int j = i ; j<n;j++){
                System.out.print("* ");
            }
            for(int j = 0 ; j<2*i;j++){
                System.out.print("  ");
            }
            for(int j = i ; j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        for(int i = 0 ; i<n;i++){
            for(int j = 0 ; j<i+1;j++){
                System.out.print("* ");
            }
            for(int j = 0 ; j<2*(n-i-1);j++){
                System.out.print("  ");
            }
            for(int j = 0 ; j<i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 4;
        pattern19(N);
    }
}
