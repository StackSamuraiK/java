package Arrays_2D;

import java.util.Scanner;

public class PascalTriangle {

    static void PrintArray(int arr [][]){
        for(int i = 0 ; i<arr.length; i++){
            for(int j=0; j<arr[i].length;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    static int[][] pascal(int n){
        int ans[][] = new int[n][]; //since column init is optional we can init it later

        for(int i =0 ; i< n; i++){

            //ith row has (i+1) cols
            ans[i] = new int [i+1]; // we have init a new array inside every row in the array

            //first and last column is always 1
            ans[i][0] = ans[i][i] = 1;

            for(int j = 1; j< i; j++){
            //lower element is sum of two above diagonal elements
            ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n");
        int n = sc.nextInt();


        int p[][] = pascal( n);
        PrintArray(p);
    }
}
