package Recursion;

public class SumSubset {

    static  void sumSubset(int [] arr , int n , int sum , int idx){
        //Base case
        if(idx >= arr.length){
            System.out.println(sum);
            return;
        }

        //Include current array item
        sumSubset(arr, n, sum + arr[idx], idx+1);

        //Exclude current array item
        sumSubset(arr, n, sum, idx+1);
    }

    public static void main(String[] args) {
        int [] arr = {1,1,1};
        sumSubset(arr, arr.length, 0, 0);
    }
}
