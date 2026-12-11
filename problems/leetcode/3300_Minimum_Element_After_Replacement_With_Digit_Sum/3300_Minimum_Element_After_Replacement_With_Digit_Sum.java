class Solution {
    public int minElement(int[] nums) {
        int ans = nums[0];
        for (int num : nums)
            ans = Math.min(getSum(num), ans);
        return ans;
    }

    private int getSum(int num) {
        int ans = 0;
        while (num != 0) {
            ans += num % 10;
            num /= 10;
        }
        return ans;
    }
}