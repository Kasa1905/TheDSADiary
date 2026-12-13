class Solution {
    static HashMap<String,Boolean> visited;
    public void findSecretWord(String[] wordlist, Master master) {
        visited=new HashMap<>();
        ArrayList<String> word_list=new ArrayList<>();
        for(int i=0;i<wordlist.length;i++)
        {
            word_list.add(wordlist[i]);
        }
        Collections.shuffle(word_list);
        for(String word:word_list)
        {
            if(visited.get(word)==null)
            {
                int char_count=master.guess(word);
                visited.put(word,true);
                if(char_count==0)
                {
                    remove_completely(word,word_list);
                    continue;
                }
                if(char_count==6)
                {
                    break;
                }
                remove(word,word_list,char_count);
            }
        }
    }
    public static void remove_completely(String source,ArrayList<String> word_list)
    {
        for(String word:word_list)
        {
            if(word.equals(source))
            {
                continue;
            }
            int curr_match_length=check_with_current_word(source,word);
            if(curr_match_length>0)
            {
                visited.put(word,true);
            }
        }
    }
    public static void remove(String source,ArrayList<String> word_list,int matching_char_count_with_secret_word)
    {
        for(String word:word_list)
        {
            if(word.equals(source))
            {
                continue;
            }
            int curr_match_length=check_with_current_word(source,word);
            if(curr_match_length<matching_char_count_with_secret_word)
            {
                visited.put(word,true);
            }
        }
    }
    public static int check_with_current_word(String source,String word)
    {
        int count=0;
        for(int i=0;i<word.length();i++)
        {
            if(word.charAt(i)==source.charAt(i))
            {
                count++;
            }
        }
        return count;
    }
}