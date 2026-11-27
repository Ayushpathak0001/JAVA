class Calculator{
    public int add(int n1,int n2){
        return n1+n2;
    }

    public double add(double n1,double n2){
        return n1+n2;
    }
    
    public int add(int n1,int n2, int n3){
        return n1+n2+n3;
    }
}
public class MethodOverloading{
    public static void main(String args[]){
        Calculator obj=new Calculator();
        int r1=obj.add(2,3);
        int r2=obj.add(2,3,6);
        double r3=obj.add(45.2,67.9);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        }
}
