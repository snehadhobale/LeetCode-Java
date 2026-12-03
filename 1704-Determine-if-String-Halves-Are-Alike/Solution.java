class Solution {

    public boolean halvesAreAlike(String s) {

        int countFirst = 0;
        int countSecond = 0;

        int mid = s.length() / 2;

        for (int i = 0; i < mid; i++) {

            if (isVowel(s.charAt(i))) {
                countFirst++;
            }

            if (isVowel(s.charAt(i + mid))) {
                countSecond++;
            }
        }

        return countFirst == countSecond;
    }

    public boolean isVowel(char ch) {

        ch = Character.toLowerCase(ch);

        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
