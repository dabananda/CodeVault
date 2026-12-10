class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = Math.abs(leftSum(i - 1, nums) - rightSum(i + 1, nums));
        }
        return ans;
    }

    private int leftSum(int x, int[] nums) {
        int sum = 0;
        for (int i = x; i >= 0; i--) {
            sum += nums[i];
        }
        return sum;
    }

    private int rightSum(int x, int[] nums) {
        int n = nums.length, sum = 0;
        for (int i = x; i < n; i++) {
            sum += nums[i];
        }
        return sum;
    }
}