// XOR Pairs less than K

class Code {
    static class Trie {
        Trie[] child = new Trie[2];
        int cnt = 0;
    }

    Trie root = new Trie();
    static final int MAXB = 15;

    void insert(int num) {
        Trie node = root;
        for (int i = MAXB; i >= 0; i--) {
            int b = (num >> i) & 1;
            if (node.child[b] == null) node.child[b] = new Trie();
            node = node.child[b];
            node.cnt++;
        }
    }

    int query(int num, int k) {
        Trie node = root;
        int res = 0;
        for (int i = MAXB; i >= 0; i--) {
            if (node == null) break;
            int nb = (num >> i) & 1;
            int kb = (k >> i) & 1;
            if (kb == 1) {
                if (node.child[nb] != null) res += node.child[nb].cnt;
                node = node.child[1 - nb];
            } else {
                node = node.child[nb];
            }
        }
        return res;
    }

    public int cntPairs(int[] arr, int k) {
        int ans = 0;
        for (int x : arr) {
            ans += query(x, k);
            insert(x);
        }
        return ans;
    }
}
