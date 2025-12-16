package Recursion;

public class SumOfSeries {

    static int sumSeries(int n){
        if( n == 0){
            return 0;
        }

        if(n % 2 == 0){
            int ans = sumSeries(n-1) - n;
            return ans;
        }

        int ans = sumSeries(n-1) + n;
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(sumSeries(5));
    }
}
