package BinarySearch;

public class implementation {
    static int binarySearch(int[]arr, int target){
        int st = 0, end = arr.length-1;
        while(st<=end){
            int mid = st+(end-st)/2;
            if(mid==target){
                return mid;
            }else if(target<mid){
                end= mid-1;
            }else{
                st = mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int num = binarySearch(arr, 10);
        if(num!=-1){
            System.out.println("target found at index "+ num);
        }else{
            System.out.println("target not found");
        }
    }
}
