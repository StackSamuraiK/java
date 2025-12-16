package Sorting_algo;

public class merge_sort {
    public static void merge(int [] arr, int l,int mid, int r){
        //define sizes of left and right sub-arrays
        int n1 = mid-l+1;
        int n2 = r-mid;

        //create 2 sub-arrays
        int [] left = new int[n1];
        int [] right = new int[n2];

        int i,j,k;
        //fill the main array with both the sorted array values with the both sub-arrays
        for(i=0;i<n1;i++) left[i] = arr[l+i];
        for(j=0;j<n2;j++) right[j] = arr[mid+1+j];

        //start overrding the main array
        i =0;
        j = 0;
        k = l;
        while(i<n1 && j<n2){
            if(left[i]<right[j])
                arr[k++] = left[i++];
            else
                arr[k++] = right[j++];
        }

        while(i<n1) arr[k++] = left[i++];
        while(j<n2) arr[k++] = right[j++];
    }
    public static void displayArr(int [] arr){
        for(int val: arr){
            System.out.print(val +" ");
        }
    }
    public static void mergeSort(int [] arr, int l , int r){
        if(l>=r) return;
        int mid = (l+r)/2;
        mergeSort(arr,l,mid);
        mergeSort(arr,mid+1,r);
        merge(arr,l,mid,r);
    }
    public static void main(String[] args) {
        int [] arr = {5,4,3,2,1};
        int n = arr.length;
        mergeSort(arr,0,n-1);
        displayArr(arr);
    }
}
