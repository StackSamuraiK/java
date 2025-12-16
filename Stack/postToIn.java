package Stack;

import java.util.Stack;

public class postToIn {
    public static void main(String[] args) {
        String str = "953+4*6/-";
        Stack<String> val = new Stack<>();
        for(int i=0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                String t = "" + ch;
                val.push(t);
            } else {
                String val2 = val.pop();
                String val1 = val.pop();
                char o = ch;
                String s = "("+val1+o+val2+")";
                val.push(s);
            }
        }
        System.out.println(val.peek());
    }
}
