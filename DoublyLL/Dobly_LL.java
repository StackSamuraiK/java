package DoublyLL;

public class Dobly_LL {

    public static class Node{
        int val;
        Node next;
        Node prev;

        Node(int val){
            this.val = val;
        }
    }

    public static void displayHead(Node head){
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.val+" ");
            temp= temp.next;
        }
        System.out.println();
    }
    public static void displayTail(Node tail){
        Node temp = tail;
        while(temp!= null){
            System.out.print(temp.val+" ");
            temp= temp.prev;
        }
        System.out.println();
    }
    public static void displayRandom(Node random){
        Node temp = random;
        while(temp.prev!= null){
            temp= temp.prev;
        }
        while(temp!= null){
            System.out.print(temp.val+" ");
            temp= temp.next;
        }
    }
    public static void insertAtTail(Node head, int x){
        Node temp = head;
        while(temp.next!= null){
            temp = temp.next;
        }
        Node new_node = new Node(x);
        temp.next = new_node;
        new_node.prev = temp;
    }
    public static Node insertAtHead(Node head, int val){
        Node new_node = new Node(val);
        new_node.next = head;
        head.prev = new_node;
        head = new_node;
        return head;
    }
    public static void insertAtAnyIndex(Node head, int val, int idx){
        Node s = head;
        for(int i = 1; i<idx;i++){
            s = s.next;
        }
        Node r = s.next;
        Node t = new Node(val);
        s.next = t;
        t.next = r;
        r.prev = t;
        t.prev = s;
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;

        displayHead(a);
//        displayTail(e);
//        displayRandom(c);
        insertAtTail(a, 40);
        displayHead(a);
        Node t = insertAtHead(a,1000);
        displayHead(t);
        insertAtAnyIndex(t,0,3);
        displayHead(t);
    }
}
