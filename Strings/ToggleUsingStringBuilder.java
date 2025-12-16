package Strings;
import java.util.*;
public class ToggleUsingStringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());

        for(int i=0; i< str.length(); i++){
            boolean flag = true; //captial -> true
            char ch = str.charAt(i);

            if(ch == ' ') continue;

            int asci = (int)ch;

            if(asci >= 97) flag = false;

            if(flag == true){
                asci += 32; //difference between capital letter and small letter asci value is  = 32
                char dh = (char)asci;
                str.setCharAt(i,dh);
            } else {
                asci -= 32; //difference between capital letter and small letter asci value is  = 32
                char dh = (char)asci;
                str.setCharAt(i,dh);
            }
        }
            System.out.println(str);
    }
}
