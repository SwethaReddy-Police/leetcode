class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < times.length; i++)
        {
            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];

            adj.get(u).add(new int[]{v,w});
        }

        ArrayList<Integer> dist = new ArrayList<>();

        for(int i = 0; i <= n; i++)
        {
            dist.add(Integer.MAX_VALUE);
        }

        dist.set(k,0);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a,b) -> a[1]-b[1]);

        pq.add(new int[]{k,0});

        while(!pq.isEmpty())
        {
            int arr[] = pq.poll();

            int node = arr[0];
            int cur_dist = arr[1];

            if(cur_dist > dist.get(node))
            {
                continue;
            }

            for(int i = 0; i < adj.get(node).size(); i++)
            {
                int neighbour[] = adj.get(node).get(i);

                int v = neighbour[0];
                int wt = neighbour[1];

                if(cur_dist + wt < dist.get(v))
                {
                    dist.set(v,cur_dist + wt);

                    pq.add(new int[]{v,dist.get(v)});
                }
            }
        }

        int ans = 0;

        for(int i = 1; i <= n; i++)
        {
            if(dist.get(i) == Integer.MAX_VALUE)
            {
                return -1;
            }

            ans = Math.max(ans,dist.get(i));
        }

        return ans;
    }
}