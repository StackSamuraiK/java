package Recursion;

public class FrogJump {

    static int minCost(int [] h , int n , int idx){
        //Base case 1- (we already are on last stone)
        if(idx == n-1){
            return 0;
        }


        int op1 = Math.abs(h[idx] - h[idx+1]) + minCost(h,n,idx+1);

        //Base case 2- (we are on secind last stone -- there will be no option 2)
        if(idx == n-2){
            return op1;
        }

        int op2 = Math.abs(h[idx] - h[idx+2]) + minCost(h,n,idx+2);

        return Math.min(op1 , op2);
    }

    public static void main(String[] args) {
        int [] h = {10, 40, 30, 20};
        System.out.println(minCost(h, h.length, 0));
    }
}
