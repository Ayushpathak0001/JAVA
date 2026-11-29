interface  College{
    default String fees(String n){
        return  "The fees is :"+n;
    }
    default String course(String name){
        return "The course is :"+name;
    }
}

interface Course{
    default String Subject(String name){
        return "The subject is :"+name;
    }
}

class Student implements College,Course{
    public String year(String year){
        return "The year is: "+ year+"rd";
    }

}

public class MultipleInheritance{
    public static void main(String args[]){
        Student obj=new Student();
        System.out.println(obj.fees("500000")+" "+obj.course("BCA")+" "+obj.Subject("JAVA")+" "+obj.year("2nd"));
    }
}