package Stack;

import java.util.Scanner;
import java.util.Stack;

public class ReverseRecusrsion {
    public static void pushAtBottom(Stack<Integer> st, int x){
        Stack<Integer> gt = new Stack<>();
        while(st.size()>0){
            gt.push(st.pop());
        }
        st.push(x);
        while(gt.size()>0){
            st.push(gt.pop());
        }
    }
    public static void reverse(Stack<Integer> st){
        if(st.size()==1) return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st,top);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements");
        int n = sc.nextInt();

        Stack<Integer> st = new Stack<>();
        for(int i=1;i<=n;i++){
            int x = sc.nextInt();
            st.push(x);
        }
        System.out.println(st);
        reverse(st);
        System.out.println(st);

    }
}
