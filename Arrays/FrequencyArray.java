package Arrays;

import java.util.Scanner;

public class FrequencyArray {

    static int[] FreqArr(int arr[]){
        int n = arr.length;
        int freq [] = new int[100001];
        for(int i=0; i<n ; i++){
            freq[arr[i]]++;
        }
        return freq;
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

        System.out.println("Enter the no. of queries");
        int q = sc.nextInt();

        int freq[] = FreqArr(arr);

        while(q>0){
            System.out.println("Enter query to be searchhed");
            int x = sc.nextInt();

            if(freq[x]>0){
                System.out.println(x +" is present");
            }
            else {
                System.out.println("Not present");
            }
        }
    }
}
