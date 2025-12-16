package Stack;

import java.util.Scanner;
import java.util.Stack;

public class sizeOfStack {
    public static void displayReverseRecursion(Stack<Integer> st){
        if(st.size()==0) return;
        int top = st.pop();
        System.out.print(top+" ");
        displayReverseRecursion(st);
        st.push(top);
    }
    public static void displayRecursion(Stack<Integer> st){
        if(st.size()==0) return;
        int top = st.pop();
        displayRecursion(st);
        System.out.print(top+" ");
        st.push(top);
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
        System.out.println("Original Stack: "+st);

        int m = st.size();
        int [] arr = new int[m];
        for(int i=arr.length-1;i>=0;i--){
            arr[i] = st.pop();
        }

        for(int i=0;i<=arr.length-1;i++){
            st.push(arr[i]);
        }
        System.out.println("Copied after array thingy: "+st);
//        System.out.println("Recursive Reverse display");
//        displayReverseRecursion(st);
        System.out.println();
        System.out.println("Recursive Display");
        displayRecursion(st);
    }
}
