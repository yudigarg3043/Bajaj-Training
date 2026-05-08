package Leetcode_Questions;
import java.util.*;

public class Merge_K_Sorted_Lists {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(new Comparator<>() {
            public int compare(ListNode a, ListNode b) {
                return a.val - b.val;
            }
        });

        for (ListNode temp : lists) {
            while (temp != null) {
                pq.add(temp);
                temp = temp.next;
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (!pq.isEmpty()) {
            ListNode newNode = pq.poll();
            temp.next = newNode;
            temp = temp.next;
            temp.next = null;
        }

        return dummy.next;
    }
}
