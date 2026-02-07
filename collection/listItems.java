package collection;

import java.util.*;

public class listItems {

    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
        List<Integer> mylist = new ArrayList<>();


        mylist.add(10);
        mylist.add(30);
        mylist.add(1,20);

        System.out.println(mylist);

        System.out.println("\n==============\n");

        List<Character>  list = new LinkedList<>();
        list.add('c');
        list.add('s');

        System.out.println(list);

        System.out.println("\n========\n");

        Stack<Integer> st = new Stack<>();
        st.push(20);
        st.push(43);
        st.push(53);
//        st.pop();
        System.out.println(st.peek());

        System.out.println(st);

        System.out.println("\n+============");

        Vector<String> vt = new Vector<>();
        vt.add("suraj");
        vt.add("roshan");
        vt.remove(0);
        System.out.println(vt);
        System.out.println("Hashset======");
            HashSet<Integer> ht = new HashSet<>();
            ht.add(10);
            ht.add(12);
            ht.add(43);
            ht.add(10);
           System.out.println(ht);
        System.out.println("Treeset");

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(20);
        ts.add(10);
        ts.add(6);
        ts.add(20);
        System.out.println(ts);

    }
}
