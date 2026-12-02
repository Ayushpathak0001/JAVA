import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String args[]){
        try ( FileWriter myObj=new FileWriter("Student.txt")){
            myObj.write("I am a student ");
            System.out.println("Text is written in the File Successfully..");
            
            
        }catch(IOException e){
            System.out.println("An Error Occured..");
            e.printStackTrace();
        }
    }
}
