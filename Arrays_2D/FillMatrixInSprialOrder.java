package Arrays_2D;

import java.util.Scanner;

public class FillMatrixInSprialOrder {

    static void PrintArray(int arr [][]){
        for(int i = 0 ; i<arr.length; i++){
            for(int j=0; j<arr[i].length;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    static int[][]  spiral(int n ){
        int arr[][] = new int[n][n];

        int topRow = 0, bottomRow = n-1, leftCol = 0, rightCol = n-1;
        int curr = 1;

        while(curr <= n*n){
            //topRow -> lc to rc
            for(int j = leftCol; j<= rightCol && curr <= n*n; j++){
                arr[topRow][j] = curr++;
            }
            topRow++;

            //rightCol -> tr to br
            for(int i=topRow; i<=bottomRow && curr <= n*n; i++){
                arr[i][rightCol] = curr++;
            }
            rightCol--;

            //bottomRow -> rc to lc
            for(int j= rightCol; j>=leftCol && curr <= n*n; j--){
                arr[bottomRow][j] = curr++;
            }
            bottomRow--;

            //leftCol -> br to tr
            for(int i=bottomRow; i>=topRow && curr <= n*n; i--){
                arr[i][leftCol] = curr++;
            }
            leftCol++;
        }
        System.out.println();
        return  arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of 'n' ");
        int n = sc.nextInt();

        int ans [][] = spiral(n);
        PrintArray(ans);
    }
}
