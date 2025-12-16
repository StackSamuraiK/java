package Stack;

public class LLImplementationOfStack {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class Stack{
        int size = 0;
        Node head = null;

        void push(int val){
            Node temp = new Node(val);
            temp.next = head;
            head = temp;
            size++;
        }
        int peek(Stack st){
            if(size == 0){
                System.out.println("Stack is Empty");
            }
            return head.val;
        }
        int pop(){
            if(head == null){
                System.out.println("Stack is empty");
                return -1;
            }
            int val = head.val;
            head = head.next;
            size--;
            return val;
        }
        void displayRecur(Node h){
            if(h == null) return;
            displayRecur(h.next);
            System.out.print(h.val +" ");
        }
        void display(){
            displayRecur(head);
            System.out.println();
        }
        void displayrev(Stack st){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        int size(){
            return size;
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.display();
        st.push(20);
        st.push(30);
        st.push(40);
        st.display();
        System.out.println(st.size());
        System.out.println(st.peek(st));
        System.out.println(st.pop());
        System.out.println(st.size());
        st.display();
    }
}
