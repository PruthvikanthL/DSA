package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NumberofLinesInFile {
    public static void main(String[] args) {
        try {

            BufferedReader bf=new BufferedReader(new FileReader("MyStory.txt"));
            int count=0;
            while(bf.readLine()!=null){
                count++;
            }
            System.out.println("Number of lines in this file : "+count);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
