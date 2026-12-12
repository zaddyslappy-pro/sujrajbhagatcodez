class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0; // largest |nums[i]|
        long max2 = 0; // second-largest |nums[i]|

        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        return max1 * max2 * 100_000L;
    }
}