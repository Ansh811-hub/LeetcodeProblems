import java.util.*;

class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }

        int max = -1;
        int secondMax = -1;

        for (int num : set) {
            if (num > max) {
                secondMax = max;
                max = num;
            }
            else if (num > secondMax) {
                secondMax = num;
            }
        }
        return secondMax;
    }
}