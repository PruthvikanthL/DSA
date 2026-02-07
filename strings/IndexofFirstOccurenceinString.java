package strings;

public class IndexofFirstOccurenceinString {
    public static void main(String[] args) {
        String haystack="sadbutsad";
        String needle="but";
        System.out.println(findOccurance(haystack,needle));
        System.out.println(findOccurAnotherApproach(haystack,needle));
    }
    // this is using inbuilt but in youtube tutorials they teached in another way
    public static int findOccurance(String str1,String str2){
        if(str1.contains(str2)){
            return str1.indexOf(str2);
        }
        return -1;
    }
    public static int findOccurAnotherApproach(String str1,String str2){
        for(int i=0;i<str1.length()-str2.length()+1;i++){
            if(str1.charAt(i)==str2.charAt(0)){
                if(str1.substring(i,str2.length()+i).equals(str2)){
                    return i;
                }
            }
        }
        return -1;
    }
}
