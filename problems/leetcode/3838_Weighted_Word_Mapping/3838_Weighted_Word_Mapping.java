class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String ans = "";
        for (String word : words)
            ans += getChar(word, weights);
        return ans;
    }
    private char getChar(String word, int[] w) {
        int sum = 0;
        for (int i = 0; i < word.length(); i++)
            sum += (w[word.charAt(i) - 'a']);
        return (char) ('z' - (sum % 26));
    } 
}