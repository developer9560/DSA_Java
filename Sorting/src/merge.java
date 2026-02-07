import javax.xml.stream.XMLEventFactory;

public class merge {
    static void merged(int[] arr, int l ,int mid, int r){
        int n1 = mid-l+1;
        int n2 = r-mid;
        int [] left = new int[n1];
        int [] right = new int [n2];
        for(int i = 0; i<n1; i++) left[i] = arr[l+i];// we can use array.copyofrange or system.arraycop y(arr, l +0 , left ,0, n1)
//        System.arraycopy(arr, l + 0, left, 0, n1);
        for(int j = 0 ; j<n2 ; j++) right[j]= arr[mid+1+j];
        int i = 0 , j = 0, k = l;
        while (i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k++] = left[i++];
            }else{
                arr[k++] = right[j++];
            }
        }

        while(i<n1){
            arr[k++]= left[i++];
        }
        while(j<n2){
            arr[k++] = right[j++];
        }

    }
    static  void mergeSort(int[] arr, int l ,int r){
        if(l>=r) return;
        int mid = l+(r-l)/2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid+1, r);
        merged(arr,l , mid, r);

    }
    public static void main(String[] args) {
        int[] arr = {2,4,1,5,6,8,93,2,56,8};
        mergeSort(arr,0,arr.length-1);
        for(int val : arr){
            System.out.print(val+" ");
        }
    }
}
