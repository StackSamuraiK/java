package Arrays;

import java.util.Scanner;

public class InPlaceReverseArray {

    static void swap(int []arr , int i ,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void ReverseArray(int []arr){
        int i = 0, j= arr.length-1;

        while(i<j){
            swap(arr , i , j);
            i++;
            j--;
        }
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

        ReverseArray(arr);
        for(int i = 0 ; i< arr.length; i ++){
            System.out.print(arr[i]+" ");
        }
    }

}
