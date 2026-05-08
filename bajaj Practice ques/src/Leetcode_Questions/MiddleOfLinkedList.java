package Leetcode_Questions;

public class MiddleOfLinkedList {
    public ListNode middleNode(ListNode head) {

        ListNode temp = head;
        int count=1;
        while(temp.next!=null){
            count++;
            temp = temp.next;
        }

        int mid = (count/2);

        ListNode temp1 = head;
        for(int i=0;i<mid;i++){
            temp1 = temp1.next;
        }
        return temp1;

    }
}
