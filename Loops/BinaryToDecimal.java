package Loops;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();

        int pow = 1;
        int ans = 0;

        while (binary>0){
            int unit_digit = binary%10;
            ans += (unit_digit * pow);
            binary /= 10;
            pow *= 2;
        }
        System.out.println(ans);
    }
}
