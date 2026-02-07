package strings;

public class ReverseOvels {
    public static void main(String[] args) {
        System.out.println(reverse("exampleallover"));
    }
    public static String reverse(String str){
        char[] ch=str.toCharArray();
        int start=0;
        int end=str.length()-1;
        while(start<end){
        if(!isVowels(ch[start])){
            start++;
        }
        else if(!isVowels(ch[end])){
            end--;
        }
        else {
            char temp=ch[start];
            ch[start]=ch[end];
            ch[end]=temp;
            start++;
            end--;
        }}
        return String.valueOf(ch);
    }
    public static boolean isVowels(char ch){
        if(ch=='a'||ch=='e'||ch=='o'||ch=='u'||ch=='i'||ch=='A'||ch=='E'||ch=='O'||ch=='U'||ch=='I'){
            return true;
        }
        return false;
    }
}
