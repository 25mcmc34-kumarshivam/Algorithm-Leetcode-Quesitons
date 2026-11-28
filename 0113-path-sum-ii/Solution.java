import java.util.*;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root,int targetSum) {
        List<List<Integer>> result=new ArrayList<>();
        visit(root,targetSum,new ArrayList<>(),result);
        return result;
    }
    private void visit(TreeNode node,int remaining,List<Integer> path,List<List<Integer>> result) {
        if(node==null) return;
        path.add(node.val);
        remaining-=node.val;
        if(node.left==null && node.right==null && remaining==0)
            result.add(new ArrayList<>(path));
        visit(node.left,remaining,path,result);
        visit(node.right,remaining,path,result);
        path.remove(path.size()-1);
    }
}
