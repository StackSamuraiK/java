package Recursion;

public class Factorial {

    static int fact(int n){
        if(n<0){
            System.out.println("Invalid input");
            return -1;
        }

        if(n == 0){
            return 1;
        }

        int subAns = fact(n-1);

        int finalAns = n * subAns;

        return finalAns;
    }

    public static void main(String[] args) {
        System.out.println(fact(5));
    }
}
