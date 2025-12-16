package Recursion;

public class Power {

    static int pow(int p , int q){
        if(q==0){
            return 1;
        }

        return pow(p , q-1) * p;
    }

    static  int pow2(int p , int q){
        if(q == 0){
            return 1;
        }

        if(q % 2 == 0){
            int smallAns = pow(p , q/2);
            return smallAns * smallAns;
        }
        int smallAns = pow(p , q/2);
        return smallAns * smallAns * p;
    }

    public static void main(String[] args) {
        System.out.println(pow(3,3));
        System.out.println(pow2(5 , 3));
    }


}
