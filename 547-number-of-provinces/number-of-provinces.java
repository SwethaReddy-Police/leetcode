import java.util.*;

class Solution {

    public int findCircleNum(int[][] isConnected) {

        int V = isConnected.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Convert matrix into adjacency list
        for(int i = 0; i < V; i++)
        {
            ArrayList<Integer> al = new ArrayList<>();

            for(int j = 0; j < V; j++)
            {
                if(isConnected[i][j] == 1 && i != j)
                {
                    al.add(j);
                }
            }
            adj.add(al);
        }

        // DFS
        int[] vis = new int[V];
        int cnt = 0;

        for(int i = 0; i < V; i++)
        {
            if(vis[i] == 0)
            {
                cnt++;
                dfs(i, adj, vis);
            }
        }

        return cnt;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, int[] vis)
    {
        vis[node] = 1;

        for(int it : adj.get(node))
        {
            if(vis[it] == 0)
            {
                dfs(it, adj, vis);
            }
        }
    }
}