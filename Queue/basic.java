package Queue;


import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class basic {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<String> st = new Stack<>();
        st.add("suraj");
        System.out.println(st);
        Queue<Integer> que = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        while(!q.isEmpty()){
            System.out.print(q.peek()+" ");
            que.add(q.remove());
        }
        System.out.println(q);
        System.out.println(que);
        while(!que.isEmpty()){
            q.add(que.remove());
        }
        System.out.println(q);

    }
}
