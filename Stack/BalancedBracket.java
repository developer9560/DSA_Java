package Stack;

import  java.util.Scanner;
import java.util.Stack;

public class BalancedBracket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the bracket: ");
        String str  = sc.nextLine();

        Stack<Character> st = new Stack<>();
        int n = str.length();

        for(int i =0;i<n;i++){
            char ch = str.charAt(i);
            if(ch =='('){
                st.push(ch);
            }else if(st.isEmpty()&& ch==')'){
                System.out.println("false");
                return;
            }else if(ch==')'&& st.peek()=='('){
                st.pop();
            }
        }

        if(st.isEmpty()){
            System.out.println("true");
        }else{
            System.out.println("false");
        }


    }
}
