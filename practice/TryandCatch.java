import java.io.IOException;


public class TryandCatch {
    public static void main(String args[]){
        int i=0;
        int j=18;
     try{
        int k=j/i;
        System.out.println(k);
     }catch(ArithmeticException e){
        System.out.println("Something went wrong");
     }
        int l=j/9;
        System.out.println(l);


        
    }
    
}
