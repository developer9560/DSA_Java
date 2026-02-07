package LinkedList;

public class insertAtEnd {
    static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    static class linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0;

        void display(){
            Node temp = head;
            while(temp!= null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        void reverse(Node head){
            if(head==null)return;
            reverse(head.next);
            System.out.print(head.data+" ");
        }

        void insertAtEnd(int data){ // without using the tail , only use of head pointer
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                size++;
                return;
            }
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
            tail = newNode;
            size++;
            return;
        }

        void insertAtStart(int data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                size++;
                return;
            }
            newNode.next= head;
            head = newNode;
            size++;
            return;
        }

        void insertAtPosition(int index , int data){
            if(index>size){
                insertAtEnd(data);
                return;

            }else if(index==0){
                insertAtStart(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            for(int i = 0;i<index-1;i++){
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            size++;
        }
        void deleteAtStart(){
            if(head == null){
                System.out.println("list is already empty");
                return;
            }
            head = head.next;
            size--;
        }

        void deleteAtEnd(){
            Node temp = head;
            if(temp.next == null){
                head = null;
                System.out.println("list is an empty");
                size--;
                return;
            }
            while(temp.next.next!=null){
                temp = temp.next;
            }
            temp.next = null ;
            size--;
        }

        void deleteAtIndex(int index){
            if(index == 0){
                deleteAtStart();
                return;
            }
            if(index+1 == size){
                deleteAtEnd();
                return;
            }else if(index>size){
                System.out.println("index is greater than the list size " + " " + size);
                return;
            }
            Node temp = head;
            for(int i = 0; i<index-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }

        int getElementAt(int index){
            if(index>=size){
                System.out.println(" wrong Index , list size is the "+ size);
                return -1;
            }
            if(head == null){
                return -1;
            }
            Node temp = head;
            for(int i = 0; i<index; i++){
                temp = temp.next;
            }
//            System.out.println(temp.data);
            return temp.data;
        }



        void size(){
            System.out.println(size);
        }
    }

    public static void main(String[] args) {

        linkedlist list = new linkedlist();
//        list.display();
        list.insertAtEnd(5);
        list.insertAtEnd(20);
        list.insertAtEnd(15);
        list.insertAtStart(10);
        list.insertAtStart(30);
        list.insertAtPosition(2,50);
        list.size();
        list.display();


    }
}
