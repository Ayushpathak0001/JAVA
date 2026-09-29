import java.util.*;
public class AreaOfCircle {
public static void main(String args[]){
    System.out.print("Enter Side of Circle: ");
    Scanner sc=new Scanner (System.in);
    double side=sc.nextDouble();
    double Area=3.14*(side*side);
    System.out.println("the area of a circle is "+Area);
}
}
