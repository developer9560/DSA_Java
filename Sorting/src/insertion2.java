public class insertion2 {
    public static void main(String[] args) {
        int[] arr = {9,4,2,5,1,6,7,3,8,9,7};
        for(int i = 1; i<arr.length ; i++){
            int j = i;
           while(j>0 && arr[j] <arr[j-1]){
               int temp = arr[j];
               arr[j]= arr[j-1];
               arr[j-1] = temp;
               j--;
           }
        }

        for(int val :arr){
            System.out.print(val+" ");
        }
    }
}
