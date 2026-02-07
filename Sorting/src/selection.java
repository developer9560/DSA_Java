public class selection {
    public static void main(String[] args) {
        int[] arr= {23,8,7,78,5,8,3,39,1};

        for (int i = 0; i<arr.length; i++){
           int min_idx = i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[min_idx]>arr[j]){
                    min_idx = j;
                }
            }
            int temp = arr[min_idx];
            arr[min_idx]= arr[i];
            arr[i]= temp;
        }

        for(int val : arr){
            System.out.print(val +" ");
        }
    }
}
