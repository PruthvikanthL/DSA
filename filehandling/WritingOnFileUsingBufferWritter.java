package filehandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WritingOnFileUsingBufferWritter {
    public static void main(String[] args) {
        try (FileWriter fileWriter = new FileWriter("./MyStory.txt")) {
            BufferedWriter bw=new BufferedWriter(fileWriter);
            bw.write("Hello my wolrd");
            bw.flush();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
