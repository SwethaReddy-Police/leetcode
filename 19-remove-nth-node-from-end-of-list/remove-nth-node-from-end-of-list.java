class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode temp = head;
        int c = 0;

        while(temp != null)
        {
            c++;
            temp = temp.next;
        }

        int k = c - n;

        if(k == 0)
        {
            return head.next;
        }

        temp = head;

        for(int i = 0; i < k-1; i++)
        {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;
    }
}