class Solution {
    public int eraseOverlapIntervals(int[][] arr) {

        List<int[]> al = new ArrayList<>();

        Arrays.sort(arr, (a,b) -> Integer.compare(a[0],b[0]));

        int c = 0;

        for(int i=0; i<arr.length; i++) {

            int start = arr[i][0];
            int end = arr[i][1];

            if(al.isEmpty() || start >= al.get(al.size()-1)[1]) {
                al.add(arr[i]);
            }
            else {
                c++;

                if(end < al.get(al.size()-1)[1]) {
                    al.set(al.size()-1, arr[i]);
                }
            }
        }

        return c;
    }
}