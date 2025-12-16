package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class basics {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> p = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.print(q);

        while(q.size()>0){
            int s = q.element();
            p.add(s);
            q.remove();
        }
        System.out.println();
        System.out.print(p);
    }
}
