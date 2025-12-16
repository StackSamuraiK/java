package Loops;

import java.util.Scanner;

public class pyramidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of rows");
        int r = sc.nextInt();

        for(int i = 1; i<=r ; i++){ //For rows

            for(int j = 1; j<=r-i; j++){  //For spaces
                System.out.print(" ");
            }

            for(int k = 1; k<=(2*i-1); k++){ //For stars
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
