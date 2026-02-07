public class selection2 {


    static void selectionSort(int[] arr){
        for(int i = 0 ;i<arr.length;i++){
            int min= i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[min]>arr[j]){
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i]=arr[min];
            arr[min]= temp;
        }

    }

    public static void main(String[] args) {
        int[]arr = {3,5,2,6,8,3,9,4,7,2};
        selectionSort(arr);
        for(var val : arr){
            System.out.print(val+" ");
        }

    }
}
