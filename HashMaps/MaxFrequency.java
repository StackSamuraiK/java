package HashMaps;

import java.util.*;

public class MaxFrequency {
    public static int frequency(int [] arr){
      int n = arr.length;
      Map<Integer, Integer> mp = new HashMap<>();
      for(int i=0;i<n;i++){
          if(!mp.containsKey(arr[i])){
              mp.put(arr[i],1);
          } else {
              mp.put(arr[i], mp.get(arr[i])+1);
          }
      }
      int maxFreq = 0;
      int MaxKey = -1;
      for(var e: mp.entrySet()){
          if(e.getValue()>maxFreq){
              maxFreq = e.getValue();
              MaxKey = e.getKey();
          }
      }
      return MaxKey;
    }
    public static void main(String[] args) {
        int []arr = {1,2,3,2,1,1,4,6,6,6,6,6,6};
        System.out.println(frequency(arr));
    }
}
