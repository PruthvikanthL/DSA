package filehandling;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingFile {
    public static void main(String[] args) {
        // for reading the file we have 4 ways i.e
        //1.FileInputStream
        //2.Scanner
        //3.FileReader
        //4.BufferedReader
        try {
            FileInputStream file = new FileInputStream("./Mystory.txt");

            System.out.println((char)file.read());
            // Here this fileinputsteam i.e while reading the file using this file.read() it will one by one char in ASCII value
            // if want to read in char formate we need to manualy type cast it
            int ascivalue;
            while((ascivalue=file.read())!=-1){
                System.out.print((char)ascivalue);
            }
            // for storing in string
//            String text="";
//            int ascivalue;
//            while((ascivalue=file.read())!=-1){
//               text+=(char)ascivalue;
//
//            }
//           System.out.println(text);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
