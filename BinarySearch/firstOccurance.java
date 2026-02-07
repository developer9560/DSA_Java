package BinarySearch;

public class firstOccurance {
    static int first(int[ ] arr , int target){
        int st = 0, end = arr.length-1;
        int fo = -1;
        while(st<=end){
            int mid = st+(end -st)/2;
            if(arr[mid] == target){
                fo = mid;
                end = mid-1;
            }else if(target<arr[mid]){
                end = mid -1;
            }else {
                st = mid+1;
            }
        }
        return  fo;
    }
    public static void main(String[] args) {
        int []arr = {1,4,5,5,6,7,8,9};
        int num = first(arr , 5);
        System.out.println("first time target is fdhh occuring at index "+num);
    }
}
