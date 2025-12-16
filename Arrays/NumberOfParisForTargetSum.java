package Arrays;

import java.util.Scanner;

public class NumberOfParisForTargetSum {

    static int TargetSum(int arr[] , int target){
        int n = arr.length;
        int ans = 0;

        for(int i = 0; i<n; i++){
            for(int j = i+1; j< n; j++){
                if(arr[i]+arr[j] == target){
                    ans++;
                }
            }
        }
        return  ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n = sc.nextInt();

        int arr[] = new int[n] ;

        System.out.println("Enter elements of array");
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the Target");
        int target = sc.nextInt();

        System.out.println("The target no of pairs are: " + TargetSum(arr , target));
    }
}
