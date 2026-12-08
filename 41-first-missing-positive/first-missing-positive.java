class Solution {
    public int firstMissingPositive(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], 1);
        }

        for (int j = 1; j < Integer.MAX_VALUE; j++) {
            if (!map.containsKey(j)) {
                return j;
            }
        }

        return -1;
    }
}