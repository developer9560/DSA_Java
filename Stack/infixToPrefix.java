package Stack;
import java.util.Stack;
public class infixToPrefix {
    public static void main(String[] args) {
        String infix = "a+b*(c^d-e)^(f+g*h)-i"; // prefix => -9/*+5346 , postfix ==> 953+4*6/-
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i = 0 ;i<infix.length();i++){

            char ch = infix.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48&&ascii<=57){
                String s = ""+ch;
                val.push(s);
            } else if (op.isEmpty() || op.peek() == '(' || ch == '(') {
                op.push(ch);
            }else if(ch==')'){
                while(op.peek()!='('){
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String value = o +v1+v2;
                    val.push(value);
                }
                op.pop();
            }else {
                if(ch=='+'||ch=='-'){
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String value = o +v1+v2;
                    val.push(value);
                    op.push(ch);
                }
                if(ch=='*'||ch =='/'){
                    if(op.peek()=='*'|| op.peek()=='/'){
                        String v2 = val.pop();
                        String v1 = val.pop();

                        char o = op.pop();
                        String value = o +v1+v2;
                        val.push(value);
                        op.push(ch);
                    }else {
                        op.push(ch);
                    }

                }
            }

        }


        while(val.size()>1){
            String v2 = val.pop();
            String v1 = val.pop();

            char o = op.pop();
            String value = o +v1+v2;
            val.push(value);
        }
        String prefix = val.pop();

        for(int i = 0 ;i<infix.length();i++){

            char ch = infix.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48&&ascii<=57){
                String s = ""+ch;
                val.push(s);
            } else if (op.size()==0 || op.peek() == '(' || ch == '(') {
                op.push(ch);
            }else if(ch==')'){
                while(op.peek()!='('){
                    String v2 = val.pop();
                    String v1 = val.pop();

                    char o = op.pop();
                    String value = v1+v2+o;
                    val.push(value);
                }
                op.pop();

            }else {
                if(ch=='+'||ch=='-'){
                    String v2 = val.pop();
                    String v1 = val.pop();

                    char o = op.pop();
                    String value = v1+v2+o;
                    val.push(value);
                    op.push(ch);
                }
                if(ch=='*'||ch =='/'){
                    if(op.peek()=='*'|| op.peek()=='/'){
                        String v2 = val.pop();
                        String v1 = val.pop();

                        char o = op.pop();
                        String value =v1+v2+o;
                        val.push(value);
                        op.push(ch);
                    }else {
                        op.push(ch);
                    }

                }
            }

        }

        while(val.size()>1){
            String v2 = val.pop();
            String v1 = val.pop();

            char o = op.pop();
            String value =v1+v2+o;
            val.push(value);
        }
        String postfix = val.pop();
        System.out.println(infix);
        System.out.println(prefix);
        System.out.println(postfix);
    }
}
