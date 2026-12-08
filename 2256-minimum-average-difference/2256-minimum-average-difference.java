
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAverage = prefixSum / (i + 1);
            long rightAverage = 0;

            if (i != n - 1) {
                rightAverage = (totalSum - prefixSum) / (n - i - 1);
            }

            long difference = Math.abs(leftAverage - rightAverage);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
