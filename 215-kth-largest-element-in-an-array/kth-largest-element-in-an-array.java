class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:nums)
        {
            pq.add(i);
        }
        while(k!=0)
        {
             if(k==1)
            {
                return pq.peek();
            }
            k--;
            pq.poll();
           
        }
        return pq.peek();
    }
}