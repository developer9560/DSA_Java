public class Quick2 {
    static void swap(int []arr ,int startIndex, int pivotIndex){
        int temp = arr[startIndex];
        arr[startIndex]= arr[pivotIndex];
        arr[pivotIndex]= temp;
    }
    static int partition(int[]arr, int startIndex, int lastIndex){
        int pivot = arr[startIndex];
        int count = 0;
        int i = startIndex+1;
        int j = lastIndex;
        while(i<=lastIndex){
            if(arr[i]<=pivot){
                count++;
            }
            i++;
        }
        int pivotIndex = count+startIndex;
        swap(arr, startIndex, pivotIndex);
        i = startIndex ;
        j = lastIndex;
        while(i<pivotIndex && j>pivotIndex){
            while(arr[i]<=pivot){
                i++;
            }
            while(arr[j]>pivot){
                j--;
            }
            if(i<pivotIndex && j>pivotIndex){
                swap(arr, i , j);
            }
        }
        return pivotIndex;

    }
    static void quicksort(int[] arr, int startIndex, int lastIndex){
        if(startIndex>=lastIndex) return;
        int pi = partition(arr, startIndex, lastIndex);
        quicksort(arr , startIndex, pi-1);
        quicksort(arr,pi+1, lastIndex);
    }

    public static void main(String[] args) {
        int[] arr= {8,4,1,6,3,7,9,3,2,1};
        quicksort(arr, 0, arr.length-1);
        for(int val: arr){
            System.out.print(val +" ");
        }


    }
}
