package HashMaps;

import java.util.HashSet;

public class HashSet_table_and_bag_problem {
    public static int tableMaxNum(int [] arr){
        HashSet<Integer> table = new HashSet<>();
        int n= arr.length;
        int maxNum = 0;
        for(int i=0;i<n;i++){
            if(table.contains(arr[i])){
                table.remove(arr[i]);
            } else {
                table.add(arr[i]);
                maxNum = Math.max(maxNum,table.size());
            }
        }
        return maxNum;
    }
    public static void main(String[] args) {
        int arr[] = {1,1};
        System.out.println(tableMaxNum(arr));
    }
}
