class Solution {
    public int mirrorDistance(int n) {
        StringBuilder s = new StringBuilder(String.valueOf(n)).reverse();
        int reversed = Integer.parseInt(s.toString());
        return Math.abs(n - reversed);
    }
}