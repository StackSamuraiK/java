package LinkedList;

public class LL_ImplementationByCreatingItsOwnClass {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class LinkedList {
        Node head = null;
        Node tail = null;

        void insertAtEnd(int data) {
            Node temp = new Node(data);

            if (head == null) { //list is empty
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
        }

        void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }

        void insertAtHead(int val){
            Node temp = new Node(val);
            if(head == null){
                head = tail = temp;
            }
            else {
                temp.next = head;
                head = temp;
            }
        }

        void insertAt(int idx, int val){
            Node t = new Node(val);
            Node temp = head;

            if(idx == length()){
                insertAtEnd(val);
                return;
            } else if (idx == 0) {
                insertAtHead(val);
                return;
            } else if (idx <0 || idx>length()) {
                System.out.println("Wrong index");
                return;
            }

            for(int i=1;i<=idx-1;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        int getElement(int idx){
            Node temp = head;
            for(int i=1;i<=idx;i++){
                temp =temp.next;
            }
            return temp.data;
        }

        void deleteAt(int idx){
            Node temp = head;
            if(idx == 0) head = head.next;
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            if(idx == length()-1){
                tail = temp;
            }
            temp.next = temp.next.next;
        }

        int length(){
            Node temp = head;
            int count = 0;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtEnd(5);
        ll.insertAtEnd(6);
        ll.insertAtEnd(7);
        ll.insertAtHead(4);
        ll.insertAtHead(3);
        ll.insertAt(2,100);
        ll.display();
        System.out.println();
        System.out.println(ll.getElement(4));
        ll.deleteAt(5);
        ll.display();
        System.out.println();
        System.out.println(ll.tail.data);
        ll.deleteAt(0);
        ll.display();
        System.out.println();
        System.out.println(ll.head.data);
    }
}
