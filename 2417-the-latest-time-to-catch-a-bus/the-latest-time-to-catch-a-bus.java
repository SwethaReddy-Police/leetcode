class Solution {
    public int latestTimeCatchTheBus(int[] b, int[] p, int c) {

        HashSet<Integer> set = new HashSet<>();

        Arrays.sort(b);
        Arrays.sort(p);

        int i = 0;
        int j = 0;
        int temp = 0;

        while(i < b.length) {

            temp = c;

            while(j < p.length && p[j] <= b[i] && temp > 0) {
                temp--;
                j++;
            }

            i++;
        }

        int ans;

        if(temp > 0) {
            ans = b[b.length - 1];
        }
        else {
            ans = p[j - 1] - 1;
        }

        for(int v : p) {
            set.add(v);
        }

        while(set.contains(ans)) {
            ans--;
        }

        return ans;
    }
}