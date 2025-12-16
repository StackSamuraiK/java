package Loops;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decimal = sc.nextInt();

        int pow = 1;
        int ans = 0;

        while(decimal>0){
            int parity = decimal % 2;
            ans += (parity * pow);
            decimal /= 2;
            pow *= 10;
        }
        System.out.println(ans);
    }
}
