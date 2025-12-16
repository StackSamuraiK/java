package Recursion;

public class GCD {

    static int iGCD(int x, int y){

        while(x%y != 0){
            int rem = x % y;
            x = y;
            y = rem;
        }
        return y;
    }

    static int gcd(int x , int y){

        if(y == 0) return x;

        return gcd(y , x%y);
    }

    public static void main(String[] args) {
        System.out.println(iGCD(15 , 30));
        System.out.println(gcd(15 , 3));
    }
}
