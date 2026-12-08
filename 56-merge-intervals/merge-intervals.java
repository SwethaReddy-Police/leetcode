class Solution {
    public int[][] merge(int[][] intervals) {

        List<int[]> al = new ArrayList<>();

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));

        al.add(intervals[0]);

        for(int i=1; i<intervals.length; i++) {

            int start = intervals[i][0];
            int end = intervals[i][1];

            if(al.get(al.size()-1)[1] >= start) {

                al.get(al.size()-1)[1] =
                Math.max(al.get(al.size()-1)[1], end);

            }
            else {
                al.add(intervals[i]);
            }
        }
        return al.toArray(new int[al.size()][]);
    }
}