

class Voter extends RuntimeException{
    Voter(String msg){
        super(msg);
    }
}

public class RunTimeException{
    public static void main(String args[]){
      int age=15;
      try{
      if(age<18){
         throw new Voter("You are not eligible to vote");
      }else{
        System.out.println("You can Vote");
      }
        
      }catch(Voter e){
        e.printStackTrace();

      }
      
    }
}