package Arrays;

import java.util.Scanner;

public class ReverseArray {

    static int[] ReverseArray(int arr[]){
        int n = arr.length;
        int j = 0;
        int ans[] = new int[n];

        for(int i =n-1; i>=0 ; i--){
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
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int ans[] =  ReverseArray(arr);
        System.out.println(ans);
        System.out.println("Reversed Array:");

        for (int i = 0; i < ans.length; i++){
            System.out.print(ans[i]+ " ");
        }
    }
}
