package Arrays;

import java.util.Scanner;

public class ArrayOfSquares {

    static int[] swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return arr;
    }

    static int[] reverse(int arr[]){
        int n = arr.length;
        int i = 0, j= n-1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        return arr;
    }

    static int[] SquareArray(int arr[]){
        int n = arr.length;
        int k =0;
        int []  ans  = new int[n];
        int l=0, r=n-1;

        while(l<=r){
            if(Math.abs(arr[l]) > Math.abs(arr[r])){
                ans[k++] = arr[l]*arr[l];
                l++;
            } else {
                ans[k++] = arr[r]*arr[r];
                r--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n = sc.nextInt();

        int arr[] = new int[n] ;

        System.out.println("Enter elements of array");
        for(int i = 0; i< arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int ans[] = SquareArray(arr);
        reverse(ans);
        for(int i = 0;i<n; i++){
            System.out.print(ans[i]+" ");
        }
    }
}