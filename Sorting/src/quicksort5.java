public class quicksort5 {

    static void swap(int[]arr ,int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j]= temp;
    }

    static int partition(int[]arr, int startIndex, int lastIndex){
        int pivot = arr[startIndex];
        int i= lastIndex+1;
        for(int j = lastIndex; j>startIndex; j--){
            if(arr[j]>pivot){
                i--;
                swap(arr,i, j);
            }
        }
        i--;
        swap(arr, i , startIndex);
        return i;
    }
    static void quickSort(int[]arr, int startIndex, int lastIndex){
        if(startIndex>lastIndex) return;
        int pivotIndex = partition(arr, startIndex, lastIndex);
        quickSort(arr,startIndex, pivotIndex-1);
        quickSort(arr,pivotIndex+1, lastIndex);
    }


    public static void main(String[] args) {
        int[] arr = {2,5,2,673,73,7,2,8,3};
        quickSort(arr,0, arr.length-1);
        for(int val : arr){
            System.out.print(val+" ");
        }
    }
}
