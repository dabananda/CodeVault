class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        if (n == 1)
            return new int[]{0};
        int[] ans = new int[n];
        for(int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1)
                    ans[i]++;
            }
        }
        return ans;
    }
}