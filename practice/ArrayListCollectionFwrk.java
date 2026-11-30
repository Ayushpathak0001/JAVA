import java.util.ArrayList;
import java.util.Collection;

public class ArrayListCollectionFwrk{
    public static void main(String args[]){
        Collection<Integer> list= new ArrayList<Integer>();
        list.add(5);
        list.add(6);
        list.add(2);
        list.add(9);
        list.add(10);

       for(int n:list){
        System.out.println(n);
       }
    }
    
}