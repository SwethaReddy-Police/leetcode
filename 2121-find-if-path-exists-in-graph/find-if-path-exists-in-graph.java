class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++)
        {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean vis[] = new boolean[n];

        return dfs(source, destination, adj, vis);
    }

    boolean dfs(int node, int destination, ArrayList<ArrayList<Integer>> adj, boolean vis[])
    {
        if(node == destination)
        {
            return true;
        }

        vis[node] = true;

        for(int i = 0; i < adj.get(node).size(); i++)
        {
            int neighbour = adj.get(node).get(i);

            if(!vis[neighbour])
            {
                if(dfs(neighbour, destination, adj, vis))
                {
                    return true;
                }
            }
        }

        return false;
    }
}