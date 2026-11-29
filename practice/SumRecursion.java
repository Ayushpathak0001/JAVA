public class SumRecursion {
    public static int add(int n){
        if(n>0){
            return (n)+add(n-1);
        }else{
            return 0;
        }
    
    }
    public static void main(String args[]){
        int result=add(10);
        System.out.println(result);
    }
}
