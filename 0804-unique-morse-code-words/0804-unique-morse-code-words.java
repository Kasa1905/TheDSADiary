class Solution {
    private static class Trie {
        Trie[] children = new Trie[2];
        boolean isWord = false;
    }
    private static final int[][] CONVERSION={{0,1},{1,0,0,0},{1,0,1,0},{1,0,0},{0},{0,0,1,0},{1,1,0},{0,0,0,0},{0,0},{0,1,1,1},{1,0,1},{0,1,0,0},{1,1},{1,0},{1,1,1},{0,1,1,0},{1,1,0,1},{0,1,0},{0,0,0},{1},{0,0,1},{0,0,0,1},{0,1,1},{1,0,0,1},{1,0,1,1},{1,1,0,0}};
    public int uniqueMorseRepresentations(String[] words) {
        Trie root = new Trie();
        int r = 0;
        for(String word : words) {
            Trie t = root;
            for(char ch : word.toCharArray()) {
                for(int c : CONVERSION[ch-'a']) {
                    if(t.children[c] == null) {
                        t.children[c] = new Trie();
                    }
                    t = t.children[c];
                }
            }
            if(!t.isWord) {
                r++;
                t.isWord = true;
            }
        }
        return r;
    }
}