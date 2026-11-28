import java.util.*;

class Solution {
    public int ladderLength(String beginWord,String endWord,List<String> wordList) {
        Set<String> unseen=new HashSet<>(wordList);
        if(!unseen.contains(endWord)) return 0;
        Queue<String> queue=new ArrayDeque<>();
        queue.add(beginWord);
        unseen.remove(beginWord);
        for(int distance=1;!queue.isEmpty();distance++) {
            for(int remaining=queue.size();remaining>0;remaining--) {
                String word=queue.remove();
                if(word.equals(endWord)) return distance;
                char[] chars=word.toCharArray();
                for(int i=0;i<chars.length;i++) {
                    char original=chars[i];
                    for(char c='a';c<='z';c++) {
                        if(c==original) continue;
                        chars[i]=c;
                        String next=new String(chars);
                        if(unseen.remove(next)) queue.add(next);
                    }
                    chars[i]=original;
                }
            }
        }
        return 0;
    }
}
