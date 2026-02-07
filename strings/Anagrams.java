package strings;

import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String word1="peek";
        String word2="keep";
        if(isAnagrams(word1,word2)){
            System.out.println(word1+" and "+word2+" Are Anagrams");
        }
        else{
            System.out.println(word1+" and "+word2+" Are not Anagrams");
        }
    }
    public static boolean isAnagrams(String s1,String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        char[] sent1=s1.toCharArray();
        char[] sent2=s2.toCharArray();
        Arrays.sort(sent1);
        Arrays.sort(sent2);
        if(Arrays.equals(sent1,sent2)){
            return true;
        }
        return false;
    }
}
