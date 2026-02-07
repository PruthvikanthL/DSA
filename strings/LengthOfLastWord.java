package strings;

public class LengthOfLastWord {
    public static void main(String[] args) {
        String word="Hello world";
        System.out.println("Length of last word is "+count(word));
    }
   public static int count(String str){
        str.trim();
        int countWords=0;
        for(int i=str.length()-1;i>=0;i--){
            if(str.charAt(i)!=' '){
                countWords++;
            }
            else {
                break;
            }
        }

        return countWords;

   }
}
