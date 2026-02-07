package Stack;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ArrayImplementation {

    static class Stack{
        private final int [] arr = new int[5];
        private int top =-1;

        void push(int data){
            if(size()==arr.length){
                System.out.println("overflow");
                return;
            }
            top++;
            arr[top] = data;
        }
        int pop(){
            if(top == -1){
                System.out.println("underflow");
                return -1;
            }
            int x = arr[top];
            arr[top] = 0;
            top--;
            return x;
        }

        int peek(){
            return arr[top];
        }

        void display(){
            for(int i = 0; i<=top;i++){
                System.out.print(arr[i]+" ");
            }
        }

        int size(){
            return top+1;
        }

        boolean isEmpty(){
            if(size()==0){
                return true;
            }
            return false;
        }

        boolean isFull(){
            if(size()==arr.length){
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Stack st = new  Stack();
        st.push(20);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();

    }
}
