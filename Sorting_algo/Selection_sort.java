package Sorting_algo;

public class Selection_sort {
    public  static void selection(int [] arr){
        int n = arr.length;
        for (int i=0;i<n-1;i++){
            int min = i;
            for(int j=i+1;j<n;j++){
                if(arr[min] > arr[j]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int arr[] = {6,5,4,3,2,1};
        selection(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
