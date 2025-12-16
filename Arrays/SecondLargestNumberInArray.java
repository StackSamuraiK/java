package Arrays;

import java.util.Scanner;

public class SecondLargestNumberInArray {

    static int Largest(int arr[]){
        int ans = 0;
        int n = arr.length;

        for(int i=0; i<n ; i++){
            if(arr[i]>ans){
                ans = arr[i];
            }
        }
        return ans;
    }

    static  int SecondLargest(int arr[]){
        int max = Largest(arr);

        for(int i =0; i<arr.length; i++){
            if(arr[i] == max){
                arr[i] = Integer.MIN_VALUE;
            }
        }

        int secondMax = Largest(arr);
        return secondMax;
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

        System.out.println("The second largest element in the provided array is: " + SecondLargest(arr));
    }
}
