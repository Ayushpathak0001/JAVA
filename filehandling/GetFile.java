import java.io.File;
public class GetFile {
    public static void main(String args[]){
        File myObj=new File("Student.txt");
        if(myObj.exists()){
            System.out.println("The name of the file is : "+ myObj.getName());
            System.out.println("The absolute path of the File is : "+myObj.getAbsolutePath());
            System.out.println("Can we write File : "+myObj.canWrite());
            System.out.println("Can we read File : "+myObj.canRead());
            System.err.println("The length of the File is : "+myObj.length());

        }
    }
}
