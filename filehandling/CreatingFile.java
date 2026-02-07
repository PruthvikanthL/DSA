package filehandling;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class CreatingFile {
    public static void main(String[] args) throws IOException {
        File file=new File("./MyStory.txt");
        if(file.exists()){
            System.out.println(file.isHidden());
            System.out.println(file.canWrite());
            System.out.println(file.canRead());
            file.delete();}
        file.createNewFile();
        file.setWritable(true);
        file.mkdir();//for single folder
        file.mkdirs();//for multiple folders
        for(String f:file.list()){
            System.out.println(f);
        }
        //or
        System.out.println(Arrays.toString(file.list()));
        // for mutliple files
        System.out.println(Arrays.toString(file.listFiles()));
        // for file name
        System.out.println(file.getName());
        // for getting whole path
        System.out.println(file.getAbsoluteFile());
        // for gettin whole path not file name
        System.out.println(file.getParent());
        // for chceking file or dir
        System.out.println(file.isFile());
        System.out.println(file.isDirectory());
    }
}
