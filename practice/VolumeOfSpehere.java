import java.util.*;
public class VolumeOfSpehere {

    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter tehe radius");
        double radius=sc.nextDouble();
        double volume=4.0/3.0*(3.14)*(radius*radius*radius);
        System.out.println("The volume of a spehere is : "+volume);
    }
}
