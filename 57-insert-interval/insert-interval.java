import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> list = new ArrayList<>();

        // Add existing intervals
        for (int[] interval : intervals) {
            list.add(interval);
        }

        // Add new interval
        list.add(newInterval);

        // Sort based on starting value
        list.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {

            int start = list.get(i)[0];
            int end = list.get(i)[1];

            if (ans.isEmpty() ||
                start > ans.get(ans.size() - 1)[1]) {

                ans.add(new int[]{start, end});

            } else {

                ans.get(ans.size() - 1)[1] =
                    Math.max(end, ans.get(ans.size() - 1)[1]);
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}