class Solution{
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord){
        int first = convert(firstWord);
        int second = convert(secondWord);
        int target = convert(targetWord);

        return first + second == target;
    }
    private int convert(String word){
        int number = 0;

        for(int i = 0; i < word.length(); i++){
            int digit = word.charAt(i) - 'a';
            number = number * 10 + digit; 
        }
        return number;
    }
}