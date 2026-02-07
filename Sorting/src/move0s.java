public class move0s {

    public static void main(String[] args) {
        int[] arr  = { 0,5,0,3,0,4,2 };

        for(int i = 0; i<arr.length; i++){

            for(int j = 1 ;j<arr.length-i; j++){
                if(arr[j-1]==0){
                    int temp = arr[j];
                    arr[j]= arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }

        for(var val : arr){
            System.out.print(val+" ");
        }
    }
}

