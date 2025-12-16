package Recursion;

public class SumOfElementsOfArray {

    static int sumOfArray(int []arr , int idx){
        if(idx == arr.length-1){
            return arr[idx];
        }

        int smallAns = sumOfArray(arr , idx+1);

        return smallAns + arr[idx];
    }

    public static void main(String[] args) {
        int arr[] = { 1,1 ,2,2};
        System.out.println(sumOfArray(arr , 0));
    }
}
