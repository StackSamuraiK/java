package sorting_problems;

public class sort_lexicographically {
    public static void sortFruits(String [] arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            int  min = i;
            for(int j=i+1;j<n;j++){
                if(arr[j].compareTo(arr[min])<0){
                    min = j;
                }
            }
            //swap
            String temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }
    public static void main(String[] args) {
        String [] fruits = {"cat","cotton","cot","cottage"};
        sortFruits(fruits);
        for(String i : fruits){
            System.out.print(i+" ");
        }
    }
}
