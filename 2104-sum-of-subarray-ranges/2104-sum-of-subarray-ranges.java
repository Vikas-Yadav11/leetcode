class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {
            int mini = nums[i];
            int maxi = nums[i];

            for (int j = i; j < nums.length; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);

                ans += (maxi - mini);
            }
        }

        return ans;
    }
}