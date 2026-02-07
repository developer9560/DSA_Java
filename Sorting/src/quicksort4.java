public class quicksort4 {

    static void swap(int[]arr, int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    static int partition(int[]arr, int startIndex , int lastIndex){
        int pivot = arr[lastIndex]; //choose the pivot as lase element;
        int idx = startIndex-1;

        for(int j = startIndex ; j<=lastIndex-1 ; j++){
            if(arr[j]<pivot){
                idx++;
                swap(arr,idx ,j);
            }
        }
        idx++;

        swap(arr, idx, lastIndex );
        return idx;
    }

    static void quickSort(int[]arr, int startIndex, int lastindex){
        if(startIndex < lastindex){
            int pivotIdex = partition(arr,startIndex,lastindex);
            quickSort(arr,startIndex,pivotIdex-1);
            quickSort(arr,pivotIdex+1,lastindex);
        }
    }


    public static void main(String[] args){
        int[] arr = {5,2,62,6,26,78,8};
        quickSort(arr,0, arr.length-1);
        for(var val:arr){
            System.out.print(val+" ");
        }
    }
}
