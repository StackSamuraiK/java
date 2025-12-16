package LinkedList;

public class Display_and_Length_of_LL {

    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    //Length not given
    public static void display(Node head){
        while(head != null){
            System.out.print(head.data+" ");
            head = head.next;
        }
    }

    public static void displayRecur(Node head){
        if(head == null) return; //base case
        System.out.print(head.data+" "); //self work
        displayRecur(head.next); //recursion
    }

    public static void displayReverse(Node head){
        if(head == null) return; //base case
        displayReverse(head.next); //recursion
        System.out.print(head.data+" "); //self work
    }

    public static int length(Node head){
        int count = 0;

        while (head != null){
            count++;
            head = head.next;
        }
        return count;
    }

    public static void insertAtEnd(Node head, int val){
        Node temp = new Node(val);
        Node t = head;

        while(t.next != null){
            t = t.next;
        }
        t.next =temp;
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

        display(a);
        System.out.println();
        displayRecur(a);
        System.out.println();
        displayReverse(a);
        System.out.println();
        System.out.println("Lenth of the Linked List is: "+length(a));
        insertAtEnd(a, 100);
        display(a);

    }
}
