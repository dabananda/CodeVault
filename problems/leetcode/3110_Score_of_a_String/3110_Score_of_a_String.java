class Solution {
    public int scoreOfString(String s) {
        int sum = 0, n = s.length();
        for (int i = 0; i < n - 1; i++)
            sum = sum + (Math.abs(s.charAt(i) - s.charAt(i + 1)));
        return sum;
    }
}