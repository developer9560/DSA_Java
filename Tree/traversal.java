package Tree;

import java.util.LinkedList;
import java.util.Queue;

public class traversal {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int val){
            this.data = val;
            left = null;
            right = null;
        }
    }
    static void preOrder(Node root){
        if(root == null ) return;
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    static void postOrder(Node root){
        if(root == null ) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }
    static void inOrder(Node root){
        if(root == null ) return ;
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }
    static void nthLevel(Node root , int n){
        if(root == null) return;
        if(n==1) System.out.print(root.data+" ");
        nthLevel(root.left, n-1);
        nthLevel(root.right , n-1);
    }
    static void bsf(Node root){
        if(root ==null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
           Node temp = q.peek();
           if(temp.left!=null) q.add(temp.left);
           if(temp.right!=null) q.add(temp.right);
           System.out.print(temp.data+" ");
           q.remove();
        }

    }

    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5 );
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        Node f = new Node (7);
        b.left= e;
        b.right = f;

        preOrder(root);
        System.out.println();
        postOrder(root);
        System.out.println();
        inOrder(root);
        System.out.println();
        nthLevel(root, 3);
        System.out.println();
        bsf(root);

    }
}
