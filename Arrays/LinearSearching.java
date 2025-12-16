package Arrays;

public class LinearSearching {


    public int MaxElement() {
        int arr[] = {1, 2, 3, 4, 4, 5 , 4};
        int element = 4;
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                ans = i;
                break;
            }
        }
                System.out.println("index of element: " + element + " is " + ans);
        return -1;
    }

    public static void main(String[] args) {
        LinearSearching obj = new LinearSearching();

        obj.MaxElement();
    }
}
