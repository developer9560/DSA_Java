package BinarySearch;

public class matrix {
    static void search(int[][]arr, int target){
        int n = arr.length , m = arr[0].length;
        int st = 0 , end = n*m-1;
        while(st<=end){
            int mid = st+(end-st)/2;
            int row = mid/m;
            int col = mid%m;
            if(arr[row][col]==target){
                System.out.println(row +" "+ col);
                return;
            }else if(target<arr[row][col]){
                end = mid-1;
            }else{
                st= mid+1;
            }
        }

    }
    public static void main(String[] args) {
        int [][] arr = {{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,13,16,19,20}};
        for(int i = 0 ;i <arr.length; i++){
            for(int j = 0 ;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("result");
        search(arr,10);
    }

}
