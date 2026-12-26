import java.util.*;

class Solution {
    public String[] findWords(String[] words) {
        Map<Character, Integer> map = new HashMap<>();

        String r1 = "qwertyuiop";
        String r2 = "asdfghjkl";
        String r3 = "zxcvbnm";

        for (char c : r1.toCharArray()) map.put(c, 1);
        for (char c : r2.toCharArray()) map.put(c, 2);
        for (char c : r3.toCharArray()) map.put(c, 3);

        List<String> ans = new ArrayList<>();

        for (String word : words) {
            int row = map.get(Character.toLowerCase(word.charAt(0)));
            boolean flag = true;

            for (int j = 1; j < word.length(); j++) {
                if (map.get(Character.toLowerCase(word.charAt(j))) != row) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                ans.add(word);
            }
        }

        return ans.toArray(new String[0]);
    }
}