import java.util.*;

class Solution {
    int root(int[] p,int x) { return p[x]==x ? x : (p[x]=root(p,p[x])); }
    public boolean equationsPossible(String[] equations) {
        int[] p=new int[26];
        for(int i=0;i<26;i++) p[i]=i;
        for(String e:equations) if(e.charAt(1)=='=')
            p[root(p,e.charAt(0)-'a')]=root(p,e.charAt(3)-'a');
        for(String e:equations) if(e.charAt(1)=='!' &&
            root(p,e.charAt(0)-'a')==root(p,e.charAt(3)-'a')) return false;
        return true;
    }
}
