package Arrays_2D;

import java.util.Scanner;

public class Transpose_01 {
    static void PrintArray(int arr [][]){
        for(int i = 0 ; i<arr.length; i++){
            for(int j=0; j<arr[i].length;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    static int [][] Transpose(int arr[][] , int r, int c){
        int ans [][] = new int[c][r];

        for(int i = 0; i<c ; i++){
            for(int j = 0 ; j<r; j++){
                ans[i][j] = arr[j][i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns for matrix 1");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int a[][] = new int[r][c];

        System.out.println("Enter "+ r*c +" values");
        for(int i = 0; i<r ; i++){
            for(int j = 0; j<c ; j++){
                a[i][j] = sc.nextInt();
            }
        }
        int ans[][] = Transpose(a , r ,c);
        PrintArray(ans);

    }
}
