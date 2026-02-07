public class findMissingElement {

    public static void main(String[] args) {
        int [] arr = {1,4,2,5,6,7,8,3,10};
        int n = arr.length +1;
        int max = n+1;
        int nums [] = new int[max];
        for(int i = 0;i<n-1 ;i++){
             nums[arr[i]] = 1;
        }
        for(int i = 1 ; i<max ;i++){
            if(nums[i]!=1){
                System.out.println(i);
                return;
            }
        }
    }
}
