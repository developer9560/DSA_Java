package Queue;

public class arrayImplementation {
    public static class queue{
        private int f ;
       private int r;
       private  final int[] arr;
        queue(int capacity){
            this.f = 0;
            this.r = -1;
            this.arr = new int[capacity];
        }
        void add(int x){
            if(r == arr.length-1 ){
                return;
            }
            r++;
            arr[r] = x;
        }
        int remove(){
            if(f>r){
                return arr[f];
            }
          int x = arr[f];
            arr[f]=0;
            f++;
            return x;
        }
        int peek(){
            if(f>r) return -1;
            System.out.println();
            return arr[f];
        }

        void display(){
            for(int i = f; i<=r ;i++){
                System.out.print(arr[i]+" ");
            }
        }

        int size(){
            return r-f+1;
        }

    }

    public static void main(String[] args) {
        queue q = new queue(10);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        System.out.println(q.peek());
        System.out.println(q.size());
    }
}
