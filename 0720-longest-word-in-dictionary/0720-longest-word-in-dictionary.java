class Solution {
    static final int NUM_CHARS=26;
    static class Trie{
        Trie [] children=new Trie[NUM_CHARS];
        boolean iseof;
        Trie()
        {
            
            for(int i=0;i<NUM_CHARS;i++)
            {
                children[i]=null;
            }
             iseof=false;
        }
    }
     Trie root = new Trie();
     public void insert(String word)
     {
        Trie curr = root;
        for (char c : word.toCharArray()) {
            int index = c - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new Trie();
            }
            curr = curr.children[index];
        }
        curr.iseof = true;
     }
     public boolean check(String word)
     {
        Trie curr=root;
        for(int i=0;i<word.length();i++)
        {
            int index=word.charAt(i)-'a';
            if(curr.children[index]==null)
            {
                return false;
            }
            curr=curr.children[index];
            if (!curr.iseof) {
            return false;
        }
        }
        return true;
     }
    public String longestWord(String[] words) {
        for (String word : words) {
            insert(word);
        }
        String res="";
        for(String word:words)
        {
            if(check(word))
            {
                if(word.length()>res.length()||
                (word.length() == res.length() && word.compareTo(res) < 0))
                {
                    res=word;
                }
            }
        }
        return res;
    }
}