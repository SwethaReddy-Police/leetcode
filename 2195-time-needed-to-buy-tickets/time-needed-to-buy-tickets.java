class Solution {
    public int timeRequiredToBuy(int[] arr, int k) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < arr.length; i++) {
            q.add(i);
        }

        int c = 0;

        while(!q.isEmpty()) {
            int i = q.poll();

            arr[i]--;
            c++;

            if(i == k && arr[i] == 0) {
                return c;
            }

            if(arr[i] > 0) {
                q.add(i);
            }
        }

        return c;
    }
}