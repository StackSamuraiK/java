package Queue;

public class LL_implementation_of_queues {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val =val;
        }
    }
    public static class queueLL{
        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int val){
            Node temp = new Node(val);
            if(size == 0){
                head = tail = temp;
            }
            else{
                tail.next =temp;
                tail = temp;
            }
            size ++;
        }

        public int peek(){
            return head.val;
        }

        public int remove(){
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        public void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
        }

    }

    public static void main(String[] args) {
        queueLL q = new queueLL();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.display();
        System.out.println();
        System.out.println(q.size);
    }
}
