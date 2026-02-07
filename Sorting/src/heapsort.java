public class heapsort {

        // Public API
        public static void heapSort(int[] arr){
            int length = arr.length;

            //build the heap
            for(int i = (length/2)-1; i>=0 ; i--){
                heapify(arr , length , i);
            }

            for(int i = length-1; i>0 ; i--){
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i]= temp;
                heapify(arr,i , 0);
            }
        }

        static  void heapify(int [] arr, int length , int i){
            int largestIndex = i;
            int leftIndex = 2*i+1;
            int rightIndex = leftIndex+1;

            if(leftIndex<length && arr[leftIndex]>arr[largestIndex]){
                largestIndex = leftIndex;
            }
            if(rightIndex<leftIndex && arr[rightIndex]>arr[largestIndex]){
                largestIndex = rightIndex;
            }

            if(largestIndex!=i){
                int temp = arr[largestIndex];
                arr[largestIndex] = arr[i];
                arr[i]= temp;

                heapify(arr,length,largestIndex);
            }


        }

        // Demo
        public static void main(String[] args) {
            int[] arr = {4, 10, 3, 5, 1};
            heapSort(arr);
            for (int v : arr) System.out.print(v + " "); // prints 1 3 4 5 10
        }


}
