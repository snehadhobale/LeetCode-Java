import java.util.HashMap;

class Solution{
    public int[] numberOfPairs(int[] nums){

        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int num : nums){
            map.put(num , map.getOrDefault(num, 0) + 1);
        }

        int pairs = 0;
        int leftOvers = 0;

        for(int count : map.values()){
            pairs = count / 2;
            leftOvers = count % 2;
        }

        return new int[]{pairs, leftOvers}; 
    }
}