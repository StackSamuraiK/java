package Arrays;

import java.util.Scanner;

public class EqualPartition {

    static int TotalSum(int arr[]){
        int totalSum = 0;
        for(int i=0; i<arr.length;i++){
            totalSum += arr[i];
        }
        return totalSum;
    }
    static boolean equalPattion(int arr[]){
        int totalSum = TotalSum(arr);

        int prefSum = 0;

        for (int i = 0; i<  arr.length; i++){
            prefSum += arr[i];

            int suffixSum = totalSum - prefSum;
            if(suffixSum == prefSum){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n = sc.nextInt();

        int arr[] = new int[n+1] ;

        System.out.println("Enter elements of array");
        for(int i = 1; i<= n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Equal Partition possible "+ equalPattion(arr));
    }
}
