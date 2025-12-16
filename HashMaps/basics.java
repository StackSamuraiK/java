package HashMaps;

import java.util.HashMap;
import java.util.Map;

public class basics {
    public  static void hashMaps(){
        //syntax
        Map<String , Integer> mp = new HashMap<>();

        //add element
        mp.put("abc",3);
        mp.put("xyz",4);
        mp.put("pqr",5);
        mp.put("lmn",6);
        mp.put("rst",7);

        //get values from key
        System.out.println(mp.get("abc"));
        System.out.println(mp.get("ccc"));

        //update value in key if key exist , if key dne create a new key
        mp.put("abc", 200);
        mp.put("llm",2);

        //removing elemnet
        mp.remove("xyz");

        //checking if key is present in HashMap
        System.out.println(mp.containsKey("abc")); //true
        System.out.println(mp.containsKey("slm")); //false

        //adding new entry if it dne
        System.out.println(mp.putIfAbsent("slm",2));
        System.out.println(mp.putIfAbsent("abc",3));

        //get all keys in HashMap
        System.out.println(mp.keySet());

        //get all values of HashMap
        System.out.println(mp.values());

        //get all entries of HashMap
        System.out.println(mp.entrySet());
        System.out.println();

        //traverse the HashMap

        //Method-I -- using key
        for(String key: mp.keySet()){
            System.out.printf("Age of %s is %d\n",key, mp.get(key));
        }
        System.out.println();

        //Method-II using HashMap data type i.e. Map.Entry<Data_Type_Of_Key,Data_Type_Of_Value>
        for(Map.Entry<String,Integer> e:mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
        System.out.println();

        //Method-III using "var"
        for(var e:mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
        System.out.println();
    }
    public static void main(String[] args) {
        hashMaps();
    }
}
