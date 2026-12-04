import java.util.Scanner;
class YoungerAgeException extends RuntimeException{
    YoungerAgeException(String msg){
        super (msg);
    }
    }


public class Throw{
    public static void main(String args[]){
          Scanner sc=new Scanner (System.in);

          System.out.println("Enter your age: ");
          int age=sc.nextInt();
          sc.close();
         // try{
          if(age<18){
            throw new YoungerAgeException("You Are Not Eligible To Vote: ");
          }
          else{
            System.out.println("You Are Eligible To Vote: ");
          }
        //}catch(YoungerAgeException e){
            //e.printStackTrace();
        //}
          
    }
}