import java.util.*;

public class LargestString {
    public static void main(String args[]){
    
     Scanner sc=new Scanner(System.in);
     

    
     String word= sc.nextLine();
     

     HashSet<Character> set=new HashSet<>();

     int left=0;
     int maxLength=0;

     for(int right=0;right<word.length();right++){
        while(set.contains(word.charAt(right))){
            set.remove(word.charAt(left));
            left+=1;
        }
        set.add(word.charAt(right));

        maxLength=Math.max(maxLength,right-left+1);
     }

     System.out.println(maxLength);
    
    sc.close();
        
    }
}
