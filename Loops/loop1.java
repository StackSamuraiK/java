package Loops;

import java.util.Scanner;

public class loop1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of rows");
        int r = sc.nextInt();
        for(int i = 0; i<=r;i++){
            for(int j= 1; j<=(r-i);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
