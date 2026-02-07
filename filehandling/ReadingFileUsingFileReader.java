package filehandling;

import java.io.FileReader;
import java.io.IOException;

public class ReadingFileUsingFileReader {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("./MyStory.txt")) {
            // it was also same as FileInputSteam this while reading it also give char by char
           int ascivalue;
           while((ascivalue=reader.read())!=-1){
               System.out.print((char)ascivalue);
           }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
