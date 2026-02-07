package Stack;

import java.util.Stack;

public class congetive {

    static  int[] remove(int[] arr){
        Stack<Integer> st = new Stack<>();
        for(int i = 2; i<arr.length; i++){
            if(arr[i]==arr[i-1]&& arr[i-1]!=arr[i-2]){

                if(st.isEmpty()){
                    st.push(arr[i-2]);
                }else if(st.peek()!=arr[i-2]){
                    st.push(arr[i-2]);
                }
            }
            if(arr[i-2]==arr[i-1] && arr[i-1]!=arr[i]){
                st.push(arr[i]);
            }
            if(arr[i]!=arr[i-1]&& arr[i-1]!=arr[i-2]){
                if(st.peek()==arr[i-2]){
                    st.push(arr[i-1]);
                }
            }
        }
        int[] res = new int[st.size()];
        for(int i = res.length-1 ; i>=0;i--){
            res[i] = st.pop();
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4,4,4,5,6,6,7,8,8,8,8,9};
        int [] result = remove(arr);

        for(int val:result){
            System.out.print(val+" ");
        }
    }
}
