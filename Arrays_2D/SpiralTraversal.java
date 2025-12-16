package Arrays_2D;

import java.util.Scanner;

public class SpiralTraversal {


    static void spiral(int arr[][] , int r , int c){
        int topRow = 0, bottomRow = r-1, leftCol = 0, rightCol = c-1;
        int totalEle = 0;

        while(totalEle < r*c){
            //topRow -> lc to rc
            for(int j = leftCol; j<= rightCol && totalEle < r*c; j++){
              System.out.print(arr[topRow][j] +" ");
            totalEle++;
            }
            topRow++;

            //rightCol -> tr to br
            for(int i=topRow; i<=bottomRow && totalEle < r*c; i++){
                System.out.print(arr[i][rightCol]+" ");
                totalEle++;
            }
            rightCol--;

            //bottomRow -> rc to lc
            for(int j= rightCol; j>=leftCol && totalEle < r*c ; j--){
                System.out.print(arr[bottomRow][j]+" ");
                totalEle++;
            }
            bottomRow--;

            //leftCol -> br to tr
            for(int i=bottomRow; i>=topRow && totalEle < r*c; i--){
                System.out.print(arr[i][leftCol]+" ");
                totalEle++;
            }
            leftCol++;
        }
        System.out.println();
    }

    static void SprialAntiClockwise(int arr[][] , int r , int c){
        int topRow = 0, bottomRow = r-1, leftCol = 0, rightCol = c-1;
        int totalEle = 0;

        while(totalEle < r*c){
            //leftCol -> br to tr
            for(int i=topRow; i<=bottomRow && totalEle < r*c; i++){
                System.out.print(arr[i][leftCol]+" ");
                totalEle++;
            }
            leftCol++;

            //bottomRow -> rc to lc
            for(int j= leftCol; j<=rightCol && totalEle < r*c ; j++){
                System.out.print(arr[bottomRow][j]+" ");
                totalEle++;
            }
            bottomRow--;

            //rightCol -> tr to br
            for(int i=bottomRow; i>=topRow && totalEle < r*c; i--){
                System.out.print(arr[i][rightCol]+" ");
                totalEle++;
            }
            rightCol--;

            //topRow -> lc to rc
            for(int j = rightCol; j>= leftCol && totalEle < r*c; j--){
                System.out.print(arr[topRow][j] +" ");
                totalEle++;
            }
            topRow++;
        }
        System.out.println();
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

//        spiral(arr , r ,c);
        SprialAntiClockwise(arr , r ,c);
    }
}

