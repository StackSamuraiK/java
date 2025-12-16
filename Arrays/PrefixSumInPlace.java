package Arrays;

import java.util.Scanner;

public class PrefixSumInPlace {

    static int[] PrefInPlace(int arr[]){
        for(int i = 1; i<arr.length; i++){
            arr[i] += arr[i-1];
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
        int ans [] = PrefInPlace(arr);
        for(int i =0 ; i<n ; i++){
         System.out.print(ans[i]+" ");
        }
    }
}
