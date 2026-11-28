import java.util.*;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap=new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
        for(ListNode list:lists) if(list!=null) heap.add(list);
        ListNode dummy=new ListNode(0), tail=dummy;
        while(!heap.isEmpty()) {
            ListNode node=heap.remove();
            if(node.next!=null) heap.add(node.next);
            tail.next=node;
            tail=node;
        }
        return dummy.next;
    }
}
