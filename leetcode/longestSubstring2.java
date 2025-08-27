import java.util.HashSet;

public class longestSubstring2 {
    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println("The length of the largest substring is " + lengthOfLongestSubstring(str));
    }

    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
