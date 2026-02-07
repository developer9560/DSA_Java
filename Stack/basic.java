package Stack;

import java.util.Scanner;
import java.util.Stack;

public class basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<Integer> st = new Stack<Integer>();
        Stack<Integer> temp = new Stack<>();
        Stack<Integer> cp = new Stack<>();

        st.push(10);
        st.push(30);
        st.push(43);
        st.push(20);
        st.push(340);
        System.out.println(st);
        while(st.size()>0){
            temp.push(st.pop());
        }
        System.out.println(temp);
        while (temp.size()>0){
            cp.push(temp.pop());
        }
        System.out.println(cp);


    }
}
