public class o1_occurrence {
    public static void main(String[] args) {
        int [] arr = {1,4,5,2,5,3,5,6,5,7,5,8,5};
        int target = 5;
        int count = 0;
        for (int i  = 0; i  < arr.length; i ++) {
            if(arr[i]==target){
                count ++;
            }
        }
        System.out.println(count);
    }
}
