package Arrays;

import java.util.Scanner;

public class SortArrayOfZeroAndOne {

    static int[] SortZeroANdOne(int arr[]){
        int  n = arr.length;
        int zeros = 0;

        for(int i = 0; i<n ; i++){
            if(arr[i] == 0){
                zeros++;
            }
        }

        for(int i = 0; i<n; i++){
            if(i<zeros){
                arr[i] = 0;
            } else{
                arr[i] = 1;
            }
        }
        return arr;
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

        int ans[] = SortZeroANdOne(arr);

        for(int i =0; i<n ; i++){
            System.out.print(ans[i] + " ");
        }

    }
}
