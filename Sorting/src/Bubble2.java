public class Bubble2 {
    public static void main(String[] args) {
        int[] arr = {9,5,2,6,1,7,9,5,7,24,6};
        for(int i = 0; i<arr.length; i++){
            boolean flag = false;
            for(int j = 1; j<arr.length-i;j++){
                if(arr[j-1]>arr[j]){
                    int temp = arr[j-1];
                    arr[j-1] =arr[j];
                    arr[j] = temp;
                    flag = true;
                }
            }
            if(flag==false) break;;
        }
        for(int val :arr){
            System.out.print(val+ " ");
        }
    }
}
