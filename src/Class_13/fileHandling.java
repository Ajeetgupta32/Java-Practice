package Class_13;
import java.io.FileWriter;
import java.io.IOException;

public class fileHandling {
    public static void main(String[] args) {
        String fileNewName = "section_C.text";
        try(FileWriter newFile = new FileWriter(fileNewName)){
            newFile.write("This is a last class of section c");
            newFile.flush();
            System.out.println("The file has been written to:"+fileNewName);
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
