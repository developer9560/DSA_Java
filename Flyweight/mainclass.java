package Flyweight;

public class mainclass {
    public static void main(String[] args) {
        TreeType mangoType = TreeFactory.getTreeType("mango","green","rough");
        Tree t1 = new Tree(10, 20 , mangoType);
        Tree t2 = new Tree(20, 29, mangoType);
        t1.draw();
        t2.draw();
        System.out.println("helo");
    }
}
