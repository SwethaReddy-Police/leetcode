/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ArrayList<Integer>al=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null)
        {
            al.add(temp.val);
            temp=temp.next;
        }
        int max=Integer.MIN_VALUE;
        int i=0;
        int j=al.size()-1;
        while(i<=j)
        {
            int sum=0;
            sum=al.get(i)+al.get(j);
            max=Math.max(max,sum);
            i++;
            j--;
        }
        return max;
    }
}