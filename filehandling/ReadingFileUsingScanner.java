package filehandling;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadingFileUsingScanner {
    public static void main(String[] args) {
    try {
        File fl = new File("./Mystory.txt");
        Scanner sc = new Scanner(fl);
//        while (sc.hasNext()) {
//            System.out.println(sc.next());
//            //if we use this hasNext and next it gives word by word not line by line
//        }
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
            //if we use this hasNextLine and nextLine gives Line by Line
        }
    }
    catch (IOException e){
        e.printStackTrace();
    }

    }
}
