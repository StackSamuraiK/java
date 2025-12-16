package Arrays;

import java.util.Scanner;

public class CountFrequency {

    static void countFreq(int arr[] , int x) {
        Scanner sc = new Scanner(System.in);
        int count = 0 ;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == x){
                count++;
            }
        }
        System.out.println("The frequency of "+x+" is "+count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n = sc.nextInt();

        int arr[] = new int[n] ;

            System.out.println("Enter elements of array");
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter element to be found");
        int x = sc.nextInt();

        countFreq(arr ,x);
    }
}
