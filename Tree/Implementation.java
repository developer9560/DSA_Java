package Tree;

public class Implementation {
    public static class Node{
       private int data;
        Node left;
        Node right;
        public Node(int val){
            this.data = val;
            left = null;
            right = null;
        }
    }
    static void display(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ "=> ");
        if(root.left!=null){
            System.out.print(root.left.data+", ");
        }else{
            System.out.print(0+", ");
        }
        if(root.right!=null){
            System.out.print(root.right.data);
        }else{
            System.out.print(0);
        }
        System.out.println();
        display(root.left);
        display(root.right);
    }

    static void preOrder(Node root){
        if(root ==null) return;
        System.out.print(root.data +" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    static int size(Node root){
        if(root==null) return 0;
        return 1+ size(root.left)+size(root.right);
    }
    static int sum(Node root){
        if(root==null)return 0;
        return root.data+sum(root.left)+sum(root.right);
    }
    static int Max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        int a = root.data;
        int b = Max(root.left);
        int c = Max(root.right);
        return Math.max(a,Math.max(b,c));
    }
    static int Min(Node root){
        if(root == null) return Integer.MAX_VALUE;
        int a = root.data;
        int b = Min(root.left);
        int c = Min(root.right);

        return Math.min(a , Math.min(b,c));
    }

    static int Product(Node root){
        if(root == null ) return 1;
        return root.data * Product(root.left)*Product(root.right);
    }
    static int height(Node root){
        if(root==null) return 0;
        if(root.left == null && root.right==null) return 0;
        return 1+ Math.max(height(root.left) , height(root.right));
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        Node aa = new Node(4);
        Node ab = new Node(5);
        Node ba = new Node(6);
        Node bb = new Node(7);
        Node aaa = new Node(8);
        root.left= a;
        root.right = b;
        a.left = aa;
        a.right = ab;
        b.left = ba;
        b.right = bb;
        aa.left= aaa;
        display(root);
        preOrder(root);
        System.out.println();
        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(Max(root));
        System.out.println(Min(root));
        System.out.println(Product(root));
        System.out.println(height(root));

    }

}
