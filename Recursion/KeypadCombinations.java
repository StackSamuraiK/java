package Recursion;

public class KeypadCombinations {

    static void combination(String dig, String res, String [] kp){
        if(dig.length() == 0){
            System.out.print(res +" ");
            return;
        }

        int currNum = dig.charAt(0) - '0';
        String currChoice = kp[currNum];

        for(int i=0; i< currChoice.length(); i++){
            combination(dig.substring(1) , res + currChoice.charAt(i), kp);
        }
    }

    public static void main(String[] args) {
        String dig = "23";
        String [] kp = {"" , "" , "abc" , "def" ,"ghi", "jkl","mno", "pqrs" ,"tuv", "wxyz"};

        combination(dig, "", kp);
    }
}
