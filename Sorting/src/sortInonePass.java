public class sortInonePass {

    public static void main(String[] args) {
        int[] arr = {2,3,4,9,6,7,8,5};
        int x = -1 , y = -1;
        for(int i = 1; i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                if(x==-1){
                    x = i-1;
                    y = i;
                }else{
                    y = i;
                }
            }
        }
        int temp  = arr[x];
         arr[x] = arr[y];
         arr[y]= temp;

         for(var val: arr){
             System.out.print(val+" ");
         }
    }
}
