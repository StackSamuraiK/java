package Sorting_algo;

public class quick_sort {
    public static void swap(int [] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static int partition(int [] arr, int st, int end){
        int pivot = arr[st];
        int count = 0;
        for(int i=st+1;i<=end;i++){
            if(arr[i]<=pivot) count++;
        }
        int pivotIdx = st+count;
        swap(arr,st,pivotIdx);

        int i = st, j = end;

        while(i<pivotIdx && j>pivotIdx){
            while(arr[i]<=pivot) i++;
            while(arr[j]>pivot) j--;

            if(i<pivotIdx && j>pivotIdx){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
        return pivotIdx;
    }
    public static void quickSort(int [] arr, int st, int end){
        //base case
        if(st>=end) return;

        //self work
        int pi = partition(arr,st,end);

        //recursive work
        quickSort(arr,st,pi-1);
        quickSort(arr,pi+1,end);
    }
    public static void main(String[] args) {
        int [] arr = {9,8,7,6,5,4,3,2,1};
        quickSort(arr,0,arr.length-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
