import java.io.File;
public class deleteFile {
    public static void main(String args[]){
        File myObj=new File("Student.txt");
        if(myObj.delete()){
            System.out.println("File"+myObj.getName()+" is deleted successfully..");
        }
        else{
            System.out.println("Thers is a problem in deleting file....");
        }
    }
    
}
