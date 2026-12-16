class Solution {
    public boolean validPath(int n, int[][] edges, int s, int d) {

        // Step 1: Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Add edges to adjacency list
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Step 3: Create visited array
        boolean vis[] = new boolean[n];

        // Step 4: Start DFS from source to destination
        return dfs(s, d, adj, vis);
    }

    boolean dfs(int s, int d, ArrayList<ArrayList<Integer>> adj, boolean vis[]) {

        // Step 5: If current node is destination
        if(s == d) {
            return true;
        }

        // Step 6: Mark current node as visited
        vis[s] = true;

        // Step 7: Visit all neighbours of current node
        for(int i : adj.get(s)) {

            // Check if neighbour is not visited
            if(!vis[i]) {

                // Move to the neighbour using DFS
                if(dfs(i, d, adj, vis)) {
                    return true;
                }
            }
        }

        // Step 8: No path found
        return false;
    }
}
