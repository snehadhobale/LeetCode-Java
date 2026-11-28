class Solution {
    public int countBalls(int lowLimit, int highLimit) {

        int[] boxes = new int[46];

        for (int i = lowLimit; i <= highLimit; i++) {

            int num = i;
            int sum = 0;

            while (num > 0) {
                int digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }

            boxes[sum]++;
        }

        int max = 0;

        for (int count : boxes) {
            if (count > max) {
                max = count;
            }
        }

        return max;
    }
}