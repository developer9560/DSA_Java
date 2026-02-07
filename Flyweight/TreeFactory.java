package Flyweight;

import java.util.HashMap;

public class TreeFactory {
    private  static HashMap<String , TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(String name , String color, String texture){
        String key = name +"_"+color+"_"+texture;

        if(!treeTypes.containsKey(key)){
            treeTypes.put(key, new TreeType(name , color, texture));
            System.out.println("created new treetypes " + key);
        }

        return treeTypes.get(key);
    }

}
