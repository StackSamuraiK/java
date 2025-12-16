package Stack;

import java.util.Stack;

public class ArrayImplementationOfStack {
    public static class Stack{
        private int []arr = new int[5];
        private int idx = 0;
        void push(int x){
            arr[idx] = x;
            idx++;
        }
        int pop(){
            if(idx == 0) System.out.println("Stack is empty");
            int top = arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            return top;
        }
        int peek(){
            if(idx == 0) System.out.println("Stack is empty");
            return arr[idx-1];
        }
        int size(){
            return idx;
        }
        boolean isEmpty(){
            if(idx !=0) return false;
            return true;
        }
        boolean isFull(){
            if(idx == arr.length) return true;
            return false;
        }
        void display(){
            for(int i=0;i<=idx-1;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.display();// 1 2 3 4
        st.pop();
        st.display();//1 2 3
        System.out.println(st.size());//3
        System.out.println(st.peek());//3
    }
}
