package sorting_problems;

// move zeros to end preserving the order
// Approach:-
// 1- use stable sort
// 2- use bubble sort as it moves right element  to end
public class move_zeros_to_end {
    public  static  void zeroToEnd(int [] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag = false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]==0 && arr[j+1]!=0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
                if(flag == false) return;
        }
    }
    public static void main(String[] args) {
        int [] arr = {5,6,0,4,0,1};
        zeroToEnd(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
