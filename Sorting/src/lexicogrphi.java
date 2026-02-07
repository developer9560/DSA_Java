public class lexicogrphi {

    public static void main(String[] args) {
        String[] arr = {"apple","mango","papaya","guava","pineapple","banana","grapes"};

        for(int i = 0; i<arr.length; i++){
            int min_index= i;
            for(int j = i+1; j<arr.length;j++){
                if(arr[j].compareTo(arr[min_index])<0){
                    min_index= j;
                }
            }
            String temp = arr[min_index];
            arr[min_index]=arr[i];
            arr[i] = temp;
        }
        for(var a: arr){
            System.out.print(a+" ");
        }
    }
}
