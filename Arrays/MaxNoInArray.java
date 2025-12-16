package Arrays;

public class MaxNoInArray {
    public static void main(String[] args) {
        int arr[] = {5,6,1};
        int ans = 0;

        for(int i =0 ; i< 3;i++){
            if(arr[i]>ans){
                ans = arr[i];
            }
        }
            System.out.println(ans);
    }
}
