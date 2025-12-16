package Stack;

import java.util.Stack;

public class prefixToPostfix {
    public static void main(String[] args) {
        String str = "-9/*+5346";
        Stack<String> val = new Stack<>();
        for(int i=str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                String t = "" + ch;
                val.push(t);
            } else {
                String val1 = val.pop();
                String val2 = val.pop();
                char o = ch;
                String s = val1+val2+o;
                val.push(s);
            }
        }
        System.out.println(val.peek());
    }
}
