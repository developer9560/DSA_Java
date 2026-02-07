package BinarySearch;

public class searchTargetRotatedArray {

    static int minIndex(int[] arr){
        int st = 0 , end = arr.length-1;
        int ans = -1;
        while(st<=end){
            int mid = st+(end-st)/2;
            if(arr[mid]<=arr[arr.length-1]){
                ans = mid;
                end = mid-1;
            }else{
                st= mid+1;
            }
        }
        return ans;
    }
    static int find(int[] arr , int target) {
        int pivot = minIndex(arr);
        int st = 0, end = arr.length - 1;
        if (target >= arr[0] && target <= arr[pivot - 1]) {
            while (st <= end) {
                int mid = st + (end - st) / 2;
                if (arr[mid] == target) {
                    return mid;
                } else if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }
            }
        } else if (target >= arr[pivot] && target <= arr[arr.length - 1]) {
            st = pivot ;  end = arr.length-1;
            while (st <= end) {
                int mid = st + (end - st) / 2;
                if (arr[mid] == target) {
                    return mid;
                } else if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }
            }
        }

        return -1;
    }



    public static void main(String[] args) {
        int [] arr = {3,4,5,6,1,2};
        System.out.println(find(arr , 4));
    }
}
