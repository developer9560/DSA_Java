public class Quick {

    static  void swap (int[] arr, int st, int pivotIndex){
        int temp = arr[st];
        arr[st]= arr[pivotIndex];
        arr[pivotIndex] = temp;

    }
    static int partition(int [] arr, int st , int end){
        int pivot = arr[st]; // selectin the pivot element
        int i = st+1;
        int j = end;
        int count = 0;
        while(i<=end){ // count all element which is lesser than pivot for finding the correct index of the pivot
            if(arr[i]<=pivot){
                count ++;
            }
            i++;
        }
        int  pivotIndex = st + count; // pivot index will be
        swap(arr,  st , pivotIndex); // swap pivot element with their correct index;
        i = st;
        j = end;
        while (i<pivotIndex && j>pivotIndex){  // re-arrange the all element before pivot which is the lesser than pivot element ;
            while (arr[i]<=pivot){
                i++;
            }
            while(arr[j]>pivot){
                j--;
            }
            if(i<pivotIndex && j>pivotIndex){
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        return pivotIndex;

    }

    static void quickSort(int[]arr,int st, int end){
        if(st>=end) return;
        int Pi = partition(arr ,st, end);
        quickSort(arr, st, Pi-1);
        quickSort(arr, Pi+1 , end);
    }
    public static void main(String[] args) {
        int [] arr = {9,8,7,6,4,3,4,5,6,78,2,1};
        quickSort(arr,0, arr.length-1);
        for(int val: arr){
            System.out.print(val +" ");
        }
    }
}

