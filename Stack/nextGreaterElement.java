package Stack;

import java.util.Stack;

public class nextGreaterElement {
    static int[] first(int[] arr){
        int[] result = new int[arr.length];

        for(int i = 0; i<arr.length;i++){
            boolean flag = false;
            for(int j = i+1; j<arr.length;j++){
                if(flag==false) {
                    if (arr[j] > arr[i]) {
                        result[i] = arr[j];
                        flag = true;
                        break;
                    }
                }
            }
            if(!flag){
                result[i] = -1;
            }
        }
        return result;
    }

    static int[] secondWay(int[]arr){
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        result[n-1]= -1;
        st.push(arr[n-1]);
        for(int i = n-2; i>=0 ;i--){

                while( !st.isEmpty()&& st.peek()<=arr[i]){
                    st.pop();
                }
                if(st.isEmpty()) result[i] = -1;
                else result[i] = st.peek();
                st.push(arr[i]);

        }

        return result;
    }


    public static void main(String[] args) {
        int[] arr = {20 , 18, 8 ,17, 20, 20, 7 ,2, 9, 10, 2, 11, 20, 8};
        int[] result = secondWay(arr);
        for(int val :result){
            System.out.print(val+" ");
        }

    }
}
