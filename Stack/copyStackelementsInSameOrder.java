package Stack;

import java.util.Scanner;
import java.util.Stack;

public class copyStackelementsInSameOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements");
        int n = sc.nextInt();

        Stack<Integer> st = new Stack<>();
        for(int i=1;i<=n;i++){
            int x = sc.nextInt();
            st.push(x);
        }

        System.out.println("original stack: "+st);
        Stack<Integer> gt = new Stack<>();
        while(st.size()>0){
            gt.push(st.pop());
        }

        Stack<Integer> rt = new Stack<>();
        while(gt.size()>0){
            rt.push(gt.pop());
        }

        System.out.println("copied stack: "+rt);
    }
}
