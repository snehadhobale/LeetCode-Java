
class Solution {
    public String decodeMessage(String key, String message) {

        char[] map = new char[26];

        char decoded = 'a';

        for (int i = 0; i < key.length(); i++) {

            char ch = key.charAt(i);

            if (ch == ' ') {
                continue;
            }

            if (map[ch - 'a'] == '\0') {
                map[ch - 'a'] = decoded;
                decoded++;
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (ch == ' ') {
                result.append(' ');
            } else {
                result.append(map[ch - 'a']);
            }
        }

        return result.toString();
    }
}