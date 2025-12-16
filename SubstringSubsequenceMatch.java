import java.util.*;

public class SubstringSubsequenceMatch {

    // Generate all substrings of a given string
    public static List<String> generateSubstrings(String str) {
        List<String> substrings = new ArrayList<>();
        int n = str.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                substrings.add(str.substring(i, j));
            }
        }
        return substrings;
    }

    // Generate all subsequences of a given string
    public static void generateSubsequences(String str, int index, String current, List<String> result) {
        if (index == str.length()) {
            result.add(current);
            return;
        }

        // Include current character
        generateSubsequences(str, index + 1, current + str.charAt(index), result);

        // Exclude current character
        generateSubsequences(str, index + 1, current, result);
    }

    public static void main(String[] args) {
        String x = "abc";
        String y = "acb";

        List<String> substrings = generateSubstrings(x);
        List<String> subsequences = new ArrayList<>();
        generateSubsequences(y, 0, "", subsequences);

        Set<String> printed = new HashSet<>();
        int matchCount = 0;

        System.out.println("Matching substrings and subsequences:");
        for (String sub : substrings) {
            for (String seq : subsequences) {
                if (sub.equals(seq) && !printed.contains(sub)) {
                    System.out.println(sub);
                    printed.add(sub);
                    matchCount += sub.length(); // count characters in matched strings
                }
            }
        }

        System.out.println("\nTotal characters in String x: " + x.length());
        System.out.println("Total characters in String y: " + y.length());
        System.out.println("Total characters in matching strings: " + matchCount);
    }
}
