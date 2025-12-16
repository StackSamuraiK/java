package Arrays;

import java.util.Scanner;

public class EvenBeforeOdd {

    static int[] swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return arr;
    }

    static int[] EvenbeforeOdd(int arr[]) {
        int n = arr.length;
        int left = 0, right = n - 1;

        while (left < right) {
            if (arr[left] % 2 == 1 && arr[right] % 2 == 0) {
                swap(arr, left, right);
                left++;
                right--;
            }
            if (arr[left] % 2 == 0) {
                left++;
            }
            if (arr[right] % 2 == 1) {
                right--;
            }
        }
            return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n = sc.nextInt();

        int arr[] = new int[n] ;

        System.out.println("Enter elements of array");
        for(int i = 0; i< arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int ans [] = EvenbeforeOdd(arr);
        for(int i = 0; i<n ; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
