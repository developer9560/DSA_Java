package hashmap;


import java.util.LinkedList;

public class implementation {

    static class MyHashmap<K,V>{
       static final int capacity = 4;
       static final float loadFactor = 0.75f;

       private class Node{
           K key;
           V value;
           Node(K key , V value){
               this.key = key;
               this.value = value;
           }
       }
       private  int n;
       private LinkedList<Node>[] buckets;

       public MyHashmap(){
           initBuckets(capacity);
       }
       private void initBuckets(int N){// N- capacity of buckets array
            buckets = new LinkedList[N];
            for(int i = 0 ; i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }
       }

       private int hashFunction(K key){
          int hc =  key.hashCode();
          return (Math.abs(hc))% capacity;
       }

       // traversing the linkedlist and looks for a node wtih eky ,, if found it return its index otherwise it return null

       private int searchInBucket(LinkedList<Node> linkedList,K key){
           for(int i = 0; i<linkedList.size();i++){
               if(linkedList.get(i).key == key){
                   return  i;
               }
           }
           return  -1;
       }

       public int size(){
           return n;
       }
       public void put(K key , V value){
           int bucketIndex = hashFunction(key);
           LinkedList<Node> currentBucket = buckets[bucketIndex];
           int isEntryExists = searchInBucket(currentBucket, key);
           if(isEntryExists==-1){
               Node newNode = new Node(key, value);
               currentBucket.add(newNode);
               n++;
           }else {//update case
               Node currentNode = currentBucket.get(isEntryExists);
               currentNode.value = value;
           }

       }
       public  V get( K key){
            int bucketIndex = hashFunction(key);
            LinkedList<Node> currentBucket = buckets[bucketIndex];
            int isEntryExists = searchInBucket(currentBucket,key);
            if(isEntryExists!=-1){
                Node currenNode = currentBucket.get(isEntryExists);
                return currenNode.value;
            }
            return  null;
       }

       public  V remove(K key){
           int bucketIndex = hashFunction(key);
           LinkedList<Node> currentBucket = buckets[bucketIndex];
           int isEntryExists = searchInBucket(currentBucket,key);
           if(isEntryExists!=-1){
               Node currentNode = currentBucket.get(isEntryExists);
               currentBucket.remove(isEntryExists);
               n--;
               return currentNode.value;
           }
           return null;
       }

    }

    public static void main(String[] args) {
         MyHashmap<Integer,String> myHashmap = new MyHashmap<>();
         myHashmap.put(1,"suraj");
         myHashmap.put(2,"Suraj kumar");
         myHashmap.put(3,"rahul");
         myHashmap.put(4,"roshan");
         myHashmap.put(4,"ram");
        System.out.println(myHashmap.size());


    }
}
