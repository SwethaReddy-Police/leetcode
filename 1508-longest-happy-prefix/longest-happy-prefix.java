class Solution {
    public String longestPrefix(String s) {
        int n = s.length();
        if (n == 0) return "";
        int[] arr = new int[n];
        int i = 1; 
        int j = 0;
        
        while (i < n) {
            if (s.charAt(i) == s.charAt(j)) {
                j++;
                arr[i] = j;
                i++;
            } else {
                if (j == 0) {
                    arr[i] = 0;
                    i++;
                } else {
                    j = arr[j - 1];
                }
            }
        }
        return s.substring(0, arr[n - 1]);
    }
}