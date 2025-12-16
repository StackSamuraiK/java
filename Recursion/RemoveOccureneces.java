package Recursion;

import java.util.Scanner;

public class RemoveOccureneces {

    static String removeOccur(String s, int idx){
        if(idx == s.length()) return "";

        String smallAns = removeOccur(s,idx+1);

        char curr = s.charAt(idx);

        if(curr != 'a'){
            return curr + smallAns;
        } else {
            return smallAns;
        }
    }

    static  String removeOccur2(String s){
        if(s.length() == 0) return "";

        String smallAns = removeOccur2(s.substring(1));
        char curr = s.charAt(0);

        if(curr != 'a'){
            return curr + smallAns;
        } else {
            return smallAns;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeOccur(s,0));
        System.out.println(removeOccur2(s));
    }
}
