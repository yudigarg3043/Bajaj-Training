package Leetcode_Questions;

public class Palindromic_LinkedList {
    public static boolean isPalindrome(ListNode head) {
        ListNode h = head;
        ListNode slow=head,fast = head;
        ListNode reverse = null;
        while(fast!=null && fast.next!=null){
            ListNode temp = slow;
            slow=slow.next;
            fast=fast.next.next;
            temp.next=reverse;
            reverse = temp;
        }
        if(fast!=null)  slow=slow.next;
        while(slow!=null && reverse.val==slow.val){
            slow=slow.next;
            reverse=reverse.next;
        }
        return slow==null;
    }

}
