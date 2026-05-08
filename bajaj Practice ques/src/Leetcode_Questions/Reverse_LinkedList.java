package Leetcode_Questions;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


public class Reverse_LinkedList {
    public ListNode reverse(ListNode head) {
        if(head == null || head.next == null) {
            return head;
        }

        ListNode newNode = reverse(head.next);

        head.next.next = head;
        head.next = null;

        return newNode;

    }

    public ListNode reverseList(ListNode head) {
        return reverse(head);
    }
}
