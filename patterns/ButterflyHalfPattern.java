public class ButterflyHalfPattern {
    public static void pattern11(int n){
        for(int i = 0 ;i<n;i++){
            if(i%2==0){
                for(int j = 0;j<i+1;j++){
                    if(j%2==0){
                        System.out.print("1 ");
                    }else{
                        System.out.print("0 ");
                    }
                }
            }else{
                for(int j = 0;j<i+1;j++){
                    if(j%2==0){
                        System.out.print("0 ");
                    }else{
                        System.out.print("1 ");
                    }
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 5;
        pattern11(N);
    }
}
