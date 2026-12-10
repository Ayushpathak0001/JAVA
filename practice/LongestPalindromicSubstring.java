class Solution{
    public String word(String data){
         String result="";
         int left,right;
    
     
   
    for(int i=0;i<data.length();i++){
         left=i;
         right=i;
        while(left>=0 && right <data.length() && data.charAt(left) == data.charAt(right)){
            if(right-left+1 >result.length()){
                result=data.substring(left,right+1);
               

            }
             left--;
             right++;
        }
          left=i;
          right=i+1;

        while(left>=0 && right <data.length()&& data.charAt(left)==data.charAt(right)){
            if(right-left+1>result.length()){
                result=data.substring(left,right+1);
                

            }
            left--;
            right++;

        }
        
    }

    return result;

}
}

public class LongestPalindromicSubstring {
    public static void main(String args[]){
         Solution obj=new Solution();
         System.out.println(obj.word("abbac"));
    }
}
