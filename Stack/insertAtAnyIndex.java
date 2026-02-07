package Stack;

import java.util.Scanner;
import java.util.Stack;

public class insertAtAnyIndex {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(40);
        st.push(34);
        st.push(36);
        st.push(23);
        st.push(65);
        System.out.println(st);
        System.out.println("enter the index");
        Scanner sc = new Scanner(System.in);
        int idx = sc.nextInt();
        Stack<Integer> temp = new Stack<>();

        while(st.size()>idx){
            temp.push(st.pop());

        }
        System.out.println("Enter the number");
        int num = sc.nextInt();
        st.push(num);
        while(temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);

    }
}
