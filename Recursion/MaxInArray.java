package Recursion;

public class MaxInArray {
    static int maxInArray(int []arr , int idx){
        //base case
        if(idx == arr.length-1){
            return arr[idx];
        }

        //recursive work
        int smallAns = maxInArray(arr , idx+1);

        //self work
        return Math.max(smallAns , arr[idx]);
    }

    public static void main(String[] args) {
        int arr[] = { 5 ,66 ,7 ,8};
        System.out.println(maxInArray(arr , 0));
    }

}
