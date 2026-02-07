public class seperateNegativePostive {

    public static void main(String[] args) {
        int [] arr = {-1,2,-3,4-5,6-7,8-9};
        System.out.println(arr[4]);
//        while(l<r){
//            while(arr[l]<=0){
//                l++;
//            }
//            while(arr[r]>0){
//                r--;
//            }
//            if(l<r){
//                int temp = arr[l];
//                arr[l]= arr[r];
//                arr[r] = temp;
//                l++;
//                r--;
//            }
//        }
       for(int i = 0;i<arr.length; i++){
           System.out.print(arr[i]+" ");
       }
    }
}
