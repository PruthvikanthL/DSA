package filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class MergeTwoFIles {
    public static void main(String[] args) {
        try {
            File file = new File("./MyStory.txt");
            Scanner sc = new Scanner(file);
            String text="";
            while(sc.hasNextLine()){
                text+=(sc.nextLine());
                text+="\n";
            }
            System.out.println(text);
            File file1 = new File("./NewFile.txt");
            Scanner sc1 = new Scanner(file1);
            String text1="";
            while(sc1.hasNextLine()){
                text1+=(sc1.nextLine());
                text1+="\n";
            }
            System.out.println(text1);

            File file3=new File("./MergedFile.txt");
            file3.createNewFile();
            FileWriter fileWriter=new FileWriter(file3);
            fileWriter.write(text+text1);
            fileWriter.flush();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
