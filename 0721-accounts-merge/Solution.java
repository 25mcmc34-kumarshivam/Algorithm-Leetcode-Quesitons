import java.util.*;

class Solution {
    private int root(int[] parent,int x) {
        while(parent[x]!=x) {
            parent[x]=parent[parent[x]];
            x=parent[x];
        }
        return x;
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int[] parent=new int[accounts.size()];
        Map<String,Integer> owner=new HashMap<>();
        for(int i=0;i<parent.length;i++) parent[i]=i;
        for(int i=0;i<parent.length;i++) {
            List<String> account=accounts.get(i);
            for(int j=1;j<account.size();j++) {
                Integer previous=owner.putIfAbsent(account.get(j),i);
                if(previous!=null) parent[root(parent,i)]=root(parent,previous);
            }
        }
        Map<Integer,TreeSet<String>> groups=new HashMap<>();
        for(int i=0;i<parent.length;i++) groups.computeIfAbsent(root(parent,i),key -> new TreeSet<>());
        owner.forEach((email,i) -> groups.get(root(parent,i)).add(email));
        List<List<String>> result=new ArrayList<>();
        groups.forEach((i,emails) -> {
            List<String> merged=new ArrayList<>();
            merged.add(accounts.get(i).get(0));
            merged.addAll(emails);
            result.add(merged);
        });
        return result;
    }
}
