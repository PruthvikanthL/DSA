package filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WritingOnFileUsingFileWritter {
    public static void main(String[] args) {
        try {
            File file=new File("./NewFile.txt");
            file.createNewFile();
            FileWriter fl=new FileWriter(file);
            // here we have better thing i.e we can add string directly here
            String text="Hello My india";
            fl.write(text);
            fl.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
