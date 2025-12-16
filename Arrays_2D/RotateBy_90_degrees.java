package Arrays_2D;

import java.util.Scanner;

public class RotateBy_90_degrees {


    static void PrintArray(int arr [][]){
        for(int i = 0 ; i<arr.length; i++){
            for(int j=0; j<arr[i].length;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    static void Transpose(int arr[][] , int r , int c){
        for (int i = 0; i<r ;i++ ){
            for(int j = i;j<c; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }

    static void reverse(int arr[]){
        int i = 0, j=arr.length-1;

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    static void Rotate(int arr[][] , int n){
        Transpose(arr , n , n);

        for(int i = 0;i<n; i++){
            reverse(arr[i]);
        }

        PrintArray(arr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns for matrix");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        System.out.println("Enter "+ r*c +" values");
        for(int i = 0; i<r ; i++){
            for(int j = 0; j<c ; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        Rotate(arr , r );
    }
}
