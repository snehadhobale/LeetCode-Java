
import java.util.*;

class Solution {
    public List<Integer> twoOutOfThree(
            int[] nums1, int[] nums2, int[] nums3) {

        int[] frequency = new int[101];

        boolean[] seen = new boolean[101];

        List<Integer> result = new ArrayList<>();

        for (int num : nums1) {
            if (!seen[num]) {
                frequency[num]++;
                seen[num] = true;
            }
        }

        Arrays.fill(seen, false);

        for (int num : nums2) {
            if (!seen[num]) {
                frequency[num]++;
                seen[num] = true;
            }
        }

        Arrays.fill(seen, false);

        for (int num : nums3) {
            if (!seen[num]) {
                frequency[num]++;
                seen[num] = true;
            }
        }

        for (int i = 1; i <= 100; i++) {
            if (frequency[i] >= 2) {
                result.add(i);
            }
        }

        return result;
    }
}