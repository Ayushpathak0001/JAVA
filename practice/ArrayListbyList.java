import java.util.ArrayList;
import java.util.List;
public class ArrayListbyList {
    public static void main(String args[]){
        List<Integer> list=new ArrayList<Integer>();
        list.add(8);
        list.add(9);
        list.add(10);
        list.add(11);
        System.out.println(list.get(2));
        list.set(2,18);
        for(int n:list){
            System.out.println(n);
        }

    }
}
