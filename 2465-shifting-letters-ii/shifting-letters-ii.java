class Solution {
    public String shiftingLetters(String s, int[][] arr) {

        int[] nums = new int[s.length() + 1];

        for(int i = 0; i < arr.length; i++) {

            int st = arr[i][0];
            int end = arr[i][1];
            int dir = arr[i][2];

            if(dir == 1) {
                nums[st]++;
                nums[end + 1]--;
            }
            else {
                nums[st]--;
                nums[end + 1]++;
            }
        }

        StringBuilder sb = new StringBuilder();

        int shift = 0;

        for(int i = 0; i < s.length(); i++) {

            shift += nums[i];

            int ch = (s.charAt(i) - 'a' + shift % 26 + 26) % 26;

            sb.append((char)(ch + 'a'));
        }

        return sb.toString();
    }
}