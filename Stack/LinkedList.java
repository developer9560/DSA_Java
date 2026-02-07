package Stack;

public class LinkedList {
    static class Node{
        int data ;
        Node next;
        Node(int x){
            data = x;
        }
    }

    static class Stack{
        Node head = null;
        int size = 0;

        void push(int x){
            Node newNode = new Node(x);
            if(head == null){

                head = newNode;
                size++;
                return;
            }
            newNode.next = head;
            head = newNode;
            size++;
        }

        int pop(){
            if(size==0){
                System.out.println("Underflow");
                return -1;
            }
            int x = head.data;
            Node temp = head;
            head = head.next;
            temp.next = null;
            size--;
            return x;
        }

        int peek(){
            return head.data;
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(4);
        st.push(5);
        st.push(6);

        st.display();
        System.out.println("\n"+ st.size);
        System.out.println(st.peek());
    }

}
