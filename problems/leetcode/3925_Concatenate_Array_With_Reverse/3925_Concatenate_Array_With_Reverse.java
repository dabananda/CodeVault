class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = 2 * nums.length, k = 0;
        int[] ans = new int[n];
        for (int i = 0; i < nums.length; i++)
            ans[k++] = nums[i];
        for (int i = nums.length - 1; i >= 0; i--)
            ans[k++] = nums[i];
        return ans;
    }
}