package Pratice4;

import java.io.*;
public class inputOutputStream {
    public static void main(String[] args) throws IOException {
        FileInputStream fls = new FileInputStream("section_c.txt");
        int data;
        while((data=fls.read())!=-1){
            System.out.println((char)data);
        }
        fls.close();
    }
}
