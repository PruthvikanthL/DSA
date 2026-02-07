package filehandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class WritingOnFileUsingFileOutPutSteam {
    public static void main(String[] args) {
        //we can write on the file in 3 ways
        //1.FileOutPutStream
        //2.FileWritter
        //3.BufferWriter
        try{
        FileOutputStream fileOutputStream=new FileOutputStream("./MyStory.txt");
        // here also it was same like what we did in that FileInputStream which mean it takes one by one Char as input
            fileOutputStream.write(76);// it takes asci value and stores there
            // if we want to add multiple values then we need to use like this fileOutputStream.write(79); fileOutputStream.write(100);
            // like that one by one but it actually very hard and headache to add that so
            String text="hello world";
           for(char c:text.toCharArray()){
               fileOutputStream.write(c);
           }
           fileOutputStream.flush();
        }
        catch (IOException e){
            e.printStackTrace();
        }

    }
}
