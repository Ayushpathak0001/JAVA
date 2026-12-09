public class Palindrome{
    public static void main(String args[]){
        int n=121;
        int rev=0;
        int original=n;

        while(n>0){
            int digit=n%10;
            rev= rev*10+digit;
            n=n/10;


        }
        if (rev==original){
            System.out.println("No is Palindrome");
        }
        else{
            System.out.println("No is not Palindrome");
        }



    }
}