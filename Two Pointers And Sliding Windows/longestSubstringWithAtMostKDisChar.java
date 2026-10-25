import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class longestSubstringWithAtMostKDisChar {

    // Brute T=O(N^2) , S = O(256)
    // public static int find(String s, int k) {
    // int ans = 0;
    // for (int i = 0; i < s.length(); i++) {
    // Set<Character> set = new HashSet<>();
    // for (int j = i; j < s.length(); j++) {
    // set.add(s.charAt(j));

    // if (set.size() <= k) {
    // ans = Math.max(ans, j - i + 1);
    // } else {
    // break;
    // }
    // }
    // }
    // return ans;
    // }

    // Better T=O(2N) , S = O(256)
    // public static int find(String s, int k) {
    // int maxLen = 0;
    // int l = 0;
    // int r = 0;
    // int n = s.length();

    // Map<Character, Integer> map = new HashMap<>();

    // while (r < n) {

    // map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);

    // while (map.size() > k) {
    // map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
    // if (map.get(s.charAt(l)) == 0) {
    // map.remove(s.charAt(l));
    // }

    // l++;
    // }

    // if (map.size() <= k) {
    // maxLen = Math.max(maxLen, r - l + 1);
    // }
    // r++;
    // }
    // return maxLen;
    // }

    // Optimal T=O(N) , S = O(256)
    public static int find(String s, int k) {
        int maxLen = 0;
        int l = 0;
        int r = 0;
        int n = s.length();

        Map<Character, Integer> map = new HashMap<>();

        while (r < n) {

            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);

            if (map.size() > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                if (map.get(s.charAt(l)) == 0) {
                    map.remove(s.charAt(l));
                }

                l++;
            }

            if (map.size() <= k) {
                maxLen = Math.max(maxLen, r - l + 1);
            }
            r++;
        }
        return maxLen;
    }

}
