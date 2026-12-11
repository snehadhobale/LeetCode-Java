import java.util.Arrays;

class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

        // Sort boxes by units per box in descending order
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);

        int totalUnits = 0;

        for (int i = 0; i < boxTypes.length; i++) {

            int numberOfBoxes = boxTypes[i][0];
            int unitsPerBox = boxTypes[i][1];

            int boxesToLoad = Math.min(numberOfBoxes, truckSize);

            totalUnits += boxesToLoad * unitsPerBox;

            truckSize -= boxesToLoad;

            if (truckSize == 0) {
                break;
            }
        }

        return totalUnits;
    }
}
