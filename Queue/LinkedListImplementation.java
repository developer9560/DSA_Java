package Queue;

public class LinkedListImplementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static class queue{
      private   Node head = null;
      private   Node tail = null;
      private   int size = 0;

        void add(int x){
            Node newNode = new Node(x);
            if(head==null && tail == null){
                head = newNode;
                tail  = newNode;
                size++;
                return;
            }
            tail.next = newNode;
            tail = newNode;
            size++;
        }
        int remove (){
            if(head == null){
                System.out.println("queue is empty");
                return -1;
            }
            int x = head.data;
            head = head.next;
            size--;
            return x;
        }

        int peek(){
            return head.data;
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" " );
                temp = temp.next;
            }
        }

    }

    public static void main(String[] args) {
        queue q = new queue();
        q.add(10);
        q.add(20);
        q.add(30);
        System.out.println( q.remove());
        System.out.println(q.size);
        q.display();

    }
}
