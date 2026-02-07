public class constantwindow
{
    // find out the maximun sum that can you obtain by picking up four elememts congecative
    public static void main(String[] args) {
        int[] arr = {-2,4,2,6,3,8,1,9,-4,6,2};
        int k = 4;
        int i = 0;
        int j = k-1;
        int sum = 0;
        while(j<arr.length){
           int  temp = 0;
            for(int x = i ; x<=j; x++){
                temp+=arr[x];
            }
            if(temp>sum){
                sum = temp;
            }
            i++;
            j++;
        }
        System.out.println(sum);

    }
}
