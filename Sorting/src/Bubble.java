public class Bubble {

    public static void main(String[] args) {
        int[] arr = {9,8,7,6,5,4,3,2,1};
        for(int i = 0 ; i<arr.length; i++){
            boolean flag = false;
            for(int j = 1; j<arr.length-i; j++){
                if(arr[j-1]>arr[j]){
                    int temp = arr[j];
                    arr[j]= arr[j-1];
                    arr[j-1]= temp;
                    flag = true;
                }
            }
            if(flag == false){
                break;
            }
        }

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

    }
}
