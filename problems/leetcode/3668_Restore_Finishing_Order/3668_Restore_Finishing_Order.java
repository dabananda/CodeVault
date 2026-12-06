class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        HashSet<Integer> set = new HashSet();
        for (int friend : friends)
            set.add(friend);
        int[] res = new int[friends.length];
        int k = 0;
        for (int n: order) {
            if (set.contains(n))
                res[k++] = n;
        }
        return res;
    }
}