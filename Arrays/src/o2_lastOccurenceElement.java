public class o2_lastOccurenceElement {
    static int lastIndexOfOccurenceElement(int[] arr, int target){
        int idx = -1;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]==target){
                idx = i;
            }
        }
        return  idx;
    }
    static  int[] allIndex(int[] arr, int target){
        int[] arr_2 = new int[arr.length];
        int idx = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]==target){
                arr_2[idx]= i;
                idx++;
            }
        }
        return arr_2;
    }

    public static void main(String[] args) {
        PrintArray p1 = new PrintArray();
        int [] arr = {1,5,2,5,3,5,4,5,65,7,5,8,5};
        int target = 5;
        System.out.println("last occurrence of "+ target + "is "+ lastIndexOfOccurenceElement(arr,target));

        p1.PrintArrays(allIndex(arr, target));
    }
}
