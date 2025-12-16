package Queue;

public class LL_impelementation_of_Circular_queue {
    public static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

        public static class LL_cq{

        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int val){
            Node temp = new Node(val);
            if(size == 0) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            tail.next = head;
            size++;
        }
        public int remove() throws Exception{
            if(size == 0){
                throw new Exception("Queue is Empty!");
            }
            int x = head.val;
            head = head.next;
            tail.next = head;
            size--;
            return x;
        }
        public void display(){
            Node temp = head;
            System.out.print(temp.val+" ");
            temp = temp.next;
            while(temp!=head){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        public int peek(){
            return head.val;
        }
    }

    public static void main(String[] args) throws Exception{
        LL_cq q = new LL_cq();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.display();
        q.remove();
        q.display();
        System.out.println(q.peek());
    }
}
