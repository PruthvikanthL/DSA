package strings;

public class LongestSubstringWithoutRepeatingNoImports {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int[] lastIndex=new int[256];
        for(int i=0;i<256;i++){
            lastIndex[i]=-1;
        }
        int left=0,maxLength=0;
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);
            if(lastIndex[c]>=left){
                left=lastIndex[c]+1;
            }
            lastIndex[c]=right;
            int length=right-left+1;
            if(length>maxLength){
                maxLength=length;
            }
        }
        System.out.println("max length is : "+maxLength);
    }
}
