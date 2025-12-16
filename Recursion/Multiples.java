package Recursion;

public class Multiples {

    static void multiples(int n , int k ){
        //base case
        if(k == 0){
            return ;
        }

        multiples(n , k-1);
        System.out.print(n * k + " ");
    }

    public static void main(String[] args) {
        multiples(5,4);
    }
}
