class Solution {
    public int digitFrequencyScore(int n) {
        int ans = 0;
        int[] freq = new int[10];
        while (n != 0) {
            freq[n % 10]++;
            n = n / 10;
        }
        for (int i = 0; i < 10; i++)
            ans = ans + (freq[i] * i);
        return ans;
    }
}