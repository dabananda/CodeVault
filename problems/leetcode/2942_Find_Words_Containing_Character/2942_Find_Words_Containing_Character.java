class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        int n = words.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (isExists(words[i], x)) {
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean isExists(String word, char x) {
        for (int i = 0; i < word.length(); i++)
            if (word.charAt(i) == x)
                return true;
        return false;
    }
}