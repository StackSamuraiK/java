    package Recursion;

    import java.util.*;

    public class Subsequences {

        static ArrayList<String> getSSQ(String s){
            ArrayList<String> ans = new ArrayList<>();

            if(s.length() == 0){
                ans.add("");
                return ans;
            }

            ArrayList<String> smallAns = getSSQ(s.substring(1));

            for(String ss: smallAns){
                ans.add(ss);
                ans.add(s.charAt(0) + ss);
            }

            return ans;
        }

        static void PrintSSQ(String s, String currAns){
            char curr = s.charAt(0);
            String remString = s.substring(1);

            //Base case
            if(s.length() == 0){
                System.out.println(currAns);
                return;
            }

            //Current char -> included
            PrintSSQ(remString , currAns + curr);

            //Current char -> excluded
            PrintSSQ(remString , currAns);
        }

        public static void main(String[] args) {
            ArrayList<String> ans = getSSQ("abc");

            for(String ss: ans){
                System.out.println(ss + " ");
            }

            PrintSSQ("abc" , "");
        }
    }
