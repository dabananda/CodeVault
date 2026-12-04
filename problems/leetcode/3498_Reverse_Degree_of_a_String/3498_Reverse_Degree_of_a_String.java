class Solution {
    public int reverseDegree(String s) {
        int sum = 0, n = s.length();
        for (int i = 0; i < n; i++) {
            int v = 'z' - s.charAt(i) + 1;
            sum = sum + v * (i + 1);
        }
        return sum;
    }
}