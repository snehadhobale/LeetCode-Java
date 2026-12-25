
import java.util.HashMap;

class Solution {
    public int maxFreqSum(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int maxVowel = 0;
        int maxConsonant = 0;

        for (char ch : map.keySet()) {

            int frequency = map.get(ch);

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {

                maxVowel = Math.max(maxVowel, frequency);

            } else {

                maxConsonant = Math.max(maxConsonant, frequency);
            }
        }

        return maxVowel + maxConsonant;
    }
}
