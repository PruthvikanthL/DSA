package filehandling;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class OccureanceOfGivenWord {
    public static void main(String[] args) {
        try{
        File file = new File("./MyStory.txt");
        Scanner sc=new Scanner(file);
        int wordCount=0;
        String word="am";
        while(sc.hasNext()){
            if(sc.next().equals(word)){
                wordCount++;
            }
        }
            System.out.println("The Word "+word+" is occured "+wordCount +" Times in a file");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
