package Pratice4;
 import java.io.*;
public class newInputOutputstream {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos =  new FileOutputStream("secton_c.txt");
        String str = "Ajeet gupta";
        fos.write(str.getBytes());
        fos.close();
    }
}
