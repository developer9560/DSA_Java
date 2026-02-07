package Queue;

public class circularQueue {
    public static class queue{
        int f;
        int r;
        int size ;
        int [] arr;
        queue(int capacity){
            this.f = 0;
            this.r = -1;
            this.size = 0;
            this.arr = new int[capacity];
        }
        void add(int num){
            if(size==arr.length){
                System.out.println("queue is full with all index");
                return;

            }else if(r==arr.length-1 && f!=0){
                r = 0; // start pushing from starting;
                arr[r ] = num;
                size++;
                return;
            }
            r++;
            arr[r] = num;
            size++;
        }
        int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            if(f==arr.length-1&&r!=0){
                int x = arr[f];
                arr[f] = 0;
                f = 0;
                size--;
                return x;
            }
            int x = arr[f];
            arr[f]=0;
            f++;
            size--;
            return x;
        }
        int peek(){
            if(size==0){
                return -1;
            }
            return arr[f-1];
        }
        void display(){
            if(size==0){
                return ;
            }
            int i = f;
            while(i!=r){
                if(i==arr.length){
                    i=0;
                }
                System.out.print(arr[i]+" ");
                i++;
            }
            System.out.print(arr[i]+" ");
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queue q = new queue(10);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        q.add(80);
        q.add(90);
        q.add(100);




        q.display();
        System.out.println(q.size);
    }
}
