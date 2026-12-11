class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length, k = 0;
        int[] hash = new int[n];
        int[] ans = new int[2];
        for (int i = 0; i < n; i++) {
            hash[nums[i]]++;
            if (hash[nums[i]] > 1)
                ans[k++] = nums[i];
        }
        return ans;
    }
}