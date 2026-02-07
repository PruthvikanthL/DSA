package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FindLengthyLineInFIle {
    public static void main(String[] args) {
        try {
            BufferedReader bufferedReader=new BufferedReader(new FileReader("./MyStory.txt"));
            String currentLine;
            String longestLine="";
            int maxLength=0;
            while((currentLine=bufferedReader.readLine())!=null){
                if(currentLine.length()>maxLength){
                    maxLength=currentLine.length();
                    longestLine=currentLine;
                }
            }
            System.out.println(maxLength);
            System.out.println("Longest Lengthy Line is "+ longestLine);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
