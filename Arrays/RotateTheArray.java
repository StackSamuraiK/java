package Arrays;

import java.util.Scanner;

public class RotateTheArray {

    static int[] Rotate(int arr[] , int k){
        int n = arr.length;
        int ans []= new int[n];
        int j = 0;
        k = k % n;

        for(int i = n-k; i<n ; i++){
            ans[j++] = arr[i];
        }

        for(int i = 0; i< n-k; i++){
            ans[j++] = arr[i];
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

        System.out.println("Enter the value of k");
        int k = sc.nextInt();

        int ans [] = Rotate(arr,k);

        for(int i=0;i<n;i++){
            System.out.print(ans[i]+" ");
        }
    }
}
