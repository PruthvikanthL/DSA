package strings;

public class Palindrome {
    public static void main(String[] args) {
        String word="level";
        String rev="";
        for(int i=word.length()-1;i>=0;i--){
            rev=rev+word.charAt(i);
        }
        if(word.toLowerCase().equals(rev.toLowerCase())){
            System.out.println("it was Palindrome");
        }
        else{
            System.out.println("not a Palindrome");
        }

    }
}
