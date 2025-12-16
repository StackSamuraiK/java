package Recursion;

public class Print_n_To_1 {

    static  void PrintDec(int n){

        //Base case
        if(n == 1){
            System.out.print(1 + " ");
            return;
        }

        //Recursion
        PrintDec(n-1);

        //Self work
        System.out.print(n +" ");
    }

    public static void main(String[] args) {
        PrintDec(5);
    }
}
