class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (total - prefixSum) / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}