class Solution {
    public int[] sortArray(int[] nums) {
        if (nums.length <= 1) {
            return nums;
        }
        int len = nums.length;
        int[] left = new int[len / 2];
        int[] right = new int[len - len / 2];
        for (int i = 0, j = 0; i < len; i++) {
            if (i < len / 2) {
                left[i] = nums[i];
            } else {
                right[j++] = nums[i];
            }
        }
        sortArray(left);
        sortArray(right);
        merge(left, right, nums);
        return nums;
    }

    private void merge(int[] left, int[] right, int[] nums) {
        int leftSize = nums.length / 2;
        int rightSize = nums.length - leftSize;
        int l = 0, r = 0, i = 0, j = 0;
        while (l < leftSize && r < rightSize) {
            if (left[l] < right[r]) {
                nums[i++] = left[l++];
            } else {
                nums[i++] = right[r++];
            }
        }
        while (l < leftSize) {
            nums[i++] = left[l++];
        }
        while (r < rightSize) {
            nums[i++] = right[r++];
        }
    }
}