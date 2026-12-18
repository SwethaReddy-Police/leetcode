class Solution {
    public boolean canJump(int[] nums) {
        int idx=1;
        int max=nums[0];
        while(idx<nums.length)
        {
           if(max<idx) return false;
           max=Math.max(max,(idx+nums[idx]));
           idx++;
        }
        return true;
    }
}