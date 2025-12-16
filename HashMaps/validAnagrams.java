package HashMaps;
import java.util.*;
public class validAnagrams {

    public static boolean anagramUsingArray(String s1, String s2){
        if(s1.length()!=s2.length()) return false;
        int n = s1.length();
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        char res1 [] = new char[n];
        char res2 [] = new char[n];
        for(int i=0;i<n;i++){
            char ch = s1.charAt(i);
            res1[i] = ch;
        }
        for(int i=0;i<n;i++){
            char ch = s2.charAt(i);
            res2[i] = ch;
        }

        Arrays.sort(res1);
        Arrays.sort(res2);

        if(Arrays.equals(res1,res2)) return true;
        return false;
    }

        static HashMap<Character,Integer> FreqMap(String s){
            HashMap<Character, Integer> mp = new HashMap<>();
            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
                if(!mp.containsKey(ch)){
                    mp.put(ch,1);
                } else {
                    int currentFreq = mp.get(ch);
                    mp.put(ch,currentFreq+1);
                }
            }
            return mp;
        }
        static public boolean anagramUsingHashMap(String s, String t) {
            if(s.length()!=t.length()) return false;
            HashMap<Character,Integer> mp1 = FreqMap(s);
            HashMap<Character,Integer> mp2 = FreqMap(t);
            return mp1.equals(mp2);
        }

    public static void main(String[] args) {
        String s1 = "ramo";
        String s2 = "gram";
        System.out.println(anagramUsingArray(s1,s2));
        System.out.println(anagramUsingHashMap(s1,s2));
    }
}
