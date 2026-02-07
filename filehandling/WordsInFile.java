package filehandling;


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordsInFile {
    public static void main(String[] args) {
        try{
        File file=new File("./MyStory.txt");
       Scanner sc=new Scanner(file);
       int count=0;
       while(sc.hasNext()){
           count++;
           sc.next();
       }
        System.out.println("Number of words in a file : "+count);
    }catch (IOException e){
            e.printStackTrace();
        }
    }

}
