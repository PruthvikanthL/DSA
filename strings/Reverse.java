package strings;

public class Reverse {
    public static void main(String[] args) {
        String word="INTERVIEW";
        for(int i=word.length()-1;i>=0;i--){
            System.out.print(word.charAt(i));
        }
        System.out.println();
        // Another way
        char[] words=word.toCharArray();
        for(int i=word.length()-1;i>=0;i--){
            System.out.print(words[i]);
        }
        // Another was use String Buffer or Builder in that they have inbuilt method called Reverse
    }
}
