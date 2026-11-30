public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        ListNode p=head;

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(slow==fast){
                while(p!=slow){
                    p=p.next;
                    slow=slow.next;
                }
                return slow;

            }
        }
        return null;
        
    }
}