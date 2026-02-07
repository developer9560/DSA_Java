package Stack;

import java.util.Stack;

public class reverseStack {
    static void reverse(Stack<Integer>st){
        if(st.isEmpty()){
            return;
        }
        int num = st.pop();
        System.out.print(num+" ");
        reverse(st);
        st.push(num);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.add(1);
        st.add(2);
        st.add(3);
        st.add(4);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
    }
}
