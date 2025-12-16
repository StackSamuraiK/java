package Arrays;

import java.util.Scanner;

public class PrefixSum {

    static int[] PrefSum(int arr[]){
        int n = arr.length;
        int [] pref= new int[n];
        pref[0] = arr[0];

        for(int i = 1; i< n; i++){
            pref[i] = pref[i-1] + arr[i];
        }
        return pref;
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

        int ans[] = PrefSum(arr);

        for(int i = 0; i<n ; i++){
            System.out.print(ans[i]+" ");
        }
    }
}
