package hashmap;

import java.util.HashMap;
import java.util.Map;

public class findMaxFreq {
    static void findMaxFrequency(int[] arr){
        Map<Integer , Integer> mp = new HashMap<>();
        for(var num: arr){

            if(mp.containsKey(num)){
                mp.put(num, mp.get(num)+1);
            }else{
                mp.putIfAbsent(num ,1);
            }
        }
        System.out.println(mp.entrySet());
        int max = 0;
        int key = 0;
        for(var e : mp.entrySet()){
            if(e.getValue()>max){
                max = e.getValue();
                key = e.getKey();
            }
        }
        System.out.println(key + " is occuring "+ max+ " times");

    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,1,2,4};
        findMaxFrequency(arr);
    }
}
