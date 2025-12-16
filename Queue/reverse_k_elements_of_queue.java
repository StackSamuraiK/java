package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class reverse_k_elements_of_queue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        int k = 3;
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        int n = q.size();
        System.out.println(q);
        for(int i = 0;i<k;i++){
            st.push(q.remove());
        }
        while(st.size()>0) q.add(st.pop());
        for(int i=0;i<q.size()-k;i++){
            q.add(q.remove());
        }
        System.out.println(q);
    }
}
