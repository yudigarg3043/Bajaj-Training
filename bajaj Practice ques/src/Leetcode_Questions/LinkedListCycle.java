package Leetcode_Questions;

public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        if(head==null || head.next == null) return false;
        ListNode tempf = head;
        ListNode temps = head;
        while(tempf!=null && tempf.next!=null){
            tempf = tempf.next.next;
            temps = temps.next;
            if(temps==tempf) return true;
        }
        return false;
    }
}
