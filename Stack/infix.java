package Stack;

import java.util.Scanner;
import java.util.Stack;

public class infix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i=0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else if(op.size()==0 || ch=='(' || op.peek()=='('){
                op.push(ch);
            }
            else if (ch ==')') {
                while(op.peek()!='('){
                    //work
                    int val2 = val.pop();
                    int val1 = val.pop();
                    if(op.peek()=='+') val.push(val1+val2);
                    else if(op.peek()=='-') val.push(val1-val2);
                    else if(op.peek()=='*') val.push(val1*val2);
                    else if(op.peek()=='/') val.push(val1/val2);
                    op.pop();
                }
                op.pop();
            }
            else{
                if(ch=='+' || ch=='-'){
                    //work
                    int val2 = val.pop();
                    int val1 = val.pop();
                    if(op.peek()=='+') val.push(val1+val2);
                    else if(op.peek()=='-') val.push(val1-val2);
                    else if(op.peek()=='*') val.push(val1*val2);
                    else if(op.peek()=='/') val.push(val1/val2);
                    op.pop();
                    op.push(ch);
                }
                if(ch=='*'||ch=='/'){
                    if(op.peek()=='*'||op.peek()=='/'){
                        //work
                        int val2 = val.pop();
                        int val1 = val.pop();
                        if(op.peek()=='+') val.push(val1+val2);
                        else if(op.peek()=='-') val.push(val1-val2);
                        else if(op.peek()=='*') val.push(val1*val2);
                        else if(op.peek()=='/') val.push(val1/val2);
                        op.pop();
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        while(val.size()>1){
            //work
            int val2 = val.pop();
            int val1 = val.pop();
            if(op.peek()=='+') val.push(val1+val2);
            else if(op.peek()=='-') val.push(val1-val2);
            else if(op.peek()=='*') val.push(val1*val2);
            else if(op.peek()=='/') val.push(val1/val2);
            op.pop();
        }
            System.out.println(val.peek());

    }
}
