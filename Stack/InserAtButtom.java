package Stack;

import java.util.Scanner;
import java.util.Stack;

public class InserAtButtom {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        Stack<Integer> temp = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println("before inserting the stack is the\n ");
        System.out.println(st);
        System.out.println();
        System.out.println("enter the number for insert at buttm");
        int n = sc.nextInt();
        while(st.size()>0){
            temp.push(st.pop());
        }
        st.push(n);
        while (temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println("\nAfter pushing at the button");
        System.out.println(st);
    }
}

