package LinkedList;

public class basicsofLL {

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node a = new Node (2);
        Node b = new Node(3);
        Node c = new Node(4);
        Node d = new Node (5);
        a.next = b;
        b.next = c;
        c.next = d;
        Node temp =a;
        while(temp !=null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
        System.out.println();
        for(temp = a; temp!=null;temp = temp.next){
            System.out.print(temp.data+" ");
        }

    }
}
