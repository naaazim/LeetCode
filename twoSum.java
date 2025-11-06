import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] solution = new int[2];
        boolean trouve = false;
        HashMap<Integer, Integer> dict = new HashMap<>();
        for(int i = 0; i < nums.length && !trouve; i++){
            int complement = target - nums[i];
            if(dict.containsKey(complement)){
                solution[0] = dict.get(complement);
                solution[1] = i;
                trouve = true;
            }
            dict.put(nums[i], i);
        }
        return solution;
        
    }
}