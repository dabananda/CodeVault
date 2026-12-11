class Solution {
    public int[] transformArray(int[] nums) {
        int n = nums.length, even = 0, odd = 0;
        for (int num : nums) {
            if (num % 2 == 0) even++;
            else odd++;
        }
        int[] ans = new int[n];
        int k = 0;
        for (int i = 0; i < even; i++)
            ans[k++] = 0;
        for (int i = 0; i < odd; i++)
            ans[k++] = 1;
        return ans;
    }
}