package strings;

public class ReverseSent {
    public static void main(String[] args) {
        String sen="A good Example";
        System.out.println(revSent(sen));
    }
    public static String revSent(String sentance){
        String[] words=sentance.split(" +");
        StringBuilder sb=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
           sb.append(words[i]);
           sb.append(" ");
        }
        return sb.toString().trim();
    }
}
