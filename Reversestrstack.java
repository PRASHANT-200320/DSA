import java.util.*;


public class Reversestrstack {


    public static String reversestring(String str){
        Stack<Character> s = new Stack<>();
        int idx =0;

        while(idx<str.length()){
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder sb = new StringBuilder();
        while(!s.isEmpty()){

            char curr = s.pop();
            sb.append(curr);
            // sb.append((char)s.pop());
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String str = "Hello";
        String reversedstr = reversestring(str);
        System.out.println(reversedstr);
    }
}