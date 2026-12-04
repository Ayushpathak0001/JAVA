import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;

class Files{
    public void readFile() throws FileNotFoundException {
        FileInputStream rd= new FileInputStream("abc.txt");


    }
    public void writeFile() throws FileNotFoundException{
        FileOutputStream rw= new FileOutputStream("abc.txt");
    }
  
}


public class Throws{
    public static void main(String args[]){
        Files rd= new Files();
        try{
        rd.readFile();
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
        }

        System.out.println("Exception is Handeled..");
        try{

        rd.writeFile();
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
        }

        System.out.println("Exception is handeled..");
       
    }
    
}