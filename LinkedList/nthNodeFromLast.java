package LinkedList;

public class nthNodeFromLast {
    public static class Node {
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static Node NthNodeFromLast(Node head, int n){
        Node fast = head;
        Node slow = head;

        for(int i=1; i<= n; i++){
            fast = fast.next;
        }

        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(1);
        Node d = new Node(8);
        Node e = new Node(9);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        Node x = NthNodeFromLast(a,2);
        System.out.println(x.data);
    }
}
