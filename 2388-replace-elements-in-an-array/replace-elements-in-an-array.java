import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIdx = new HashMap<>();
        
        // Map each initial number to its index
        for (int i = 0; i < nums.length; i++) {
            valToIdx.put(nums[i], i);
        }
        
        // Process each replacement in $O(1)$ average time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = valToIdx.remove(oldVal);
            valToIdx.put(newVal, idx);
        }
        
        // Reconstruct the final array
        int[] ans = new int[nums.length];
        for (Map.Entry<Integer, Integer> entry : valToIdx.entrySet()) {
            ans[entry.getValue()] = entry.getKey();
        }
        
        return ans;
    }
}