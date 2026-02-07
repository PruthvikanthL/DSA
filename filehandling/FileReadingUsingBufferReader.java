package filehandling;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.IOException;

public class FileReadingUsingBufferReader {
    public static void main(String[] args) {

        try {
            FileReader file=new FileReader("./MyStory.txt");
            BufferedReader bf = new BufferedReader(file);
            // here we have addtional method called readline which is internally takes char by char only it store and while accessing
            // it gives line by line so it will helpfull for improving the performance
            System.out.println(bf.readLine());
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
