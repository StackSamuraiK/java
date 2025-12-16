package Arrays;

import java.util.Scanner;

public class LastOccurence {

    static void lastOccurence(int arr[] , int x){
        int last_occurence = -1;

        for(int i = 0; i< arr.length; i++){
            if(arr[i] == x){
                last_occurence = i;
            }
        }
        System.out.println("The last index of "+ x +" is "+last_occurence);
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

        lastOccurence(arr , x);
    }
}
