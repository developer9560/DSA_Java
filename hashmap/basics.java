package hashmap;


import java.util.HashMap;
import java.util.Map;

public class basics {
    static void hashmap(){
        Map<String , Integer> mp = new HashMap<>(); //
        mp.put("Suraj" , 21);
        mp.put("rahul",23);
        mp.put("aakash", 39);
        System.out.println(mp.get("Suraj"));
        System.out.println(mp.get("rahul"));
        mp.put("Suraj" , 80);
        System.out.println(mp.get("Suraj"));
        mp.remove("Suraj");
        System.out.println(mp.get("Suraj"));
        System.out.println(mp.containsKey("Suraj"));
        System.out.println(mp.containsKey("aakash"));
        mp.putIfAbsent("Suraj" , 34);

        //get all key
        System.out.println(mp.keySet());
        //get all value
        System.out.println(mp.values());
        //get bot key and values;
        System.out.println(mp.entrySet());

        //travers
        for(String key : mp.keySet()){
            System.out.printf("age of %s is %d\n" , key, mp.get(key));
        }
        for(Map.Entry<String, Integer> e : mp.entrySet()){
            System.out.printf ("Age of %s  is %d\n",e.getKey(),e.getValue());
        }
    }

    public static void main(String[] args){
        hashmap();
    }
}
