public class moveXposition {
    public static void moveAllx(String str,int idx,int count,String newString){
        if(idx==str.length()){
            for(int i=0;i<count;i++){
                newString+= 'x';
            }
            System.out.println(newString);
            return;
        }
        char currChar=str.charAt(idx);
        if(currChar=='x'){
            count++;
            moveAllx(str,idx+1,count,newString);
        }else{
            newString+=currChar;
            moveAllx(str,idx+1,count,newString);
        }
    }
    public static void main(String[]main){
       String str="axbxcxxd";
       moveAllx(str,0,0," ");
    }
}
 // time complexity O(n)