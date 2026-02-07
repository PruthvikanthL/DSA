package filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ConvertingFileToUppercaseFile {
    public static void main(String[] args) {
        try {
            File file = new File("./MyStory.txt");
            Scanner sc = new Scanner(file);
            String text="";
            while(sc.hasNextLine()){
                text+=sc.nextLine();
                text+="\n";
            }
            File uppercasefile=new File("./Uppercase.txt");
            uppercasefile.createNewFile();
            FileWriter fileWriter=new FileWriter(uppercasefile);
            fileWriter.write(text.toUpperCase());
            fileWriter.flush();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
