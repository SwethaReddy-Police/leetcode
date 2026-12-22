class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        int source = 0;
        int destination = graph.length - 1;
        int n = graph.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < graph.length; i++) {
            for(int j = 0; j < graph[i].length; j++) {
                adj.get(i).add(graph[i][j]);
            }
        }

        ArrayList<Integer> al = new ArrayList<>();

        dfs2(source, adj, destination, al);

        return ans;
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> adj, int dest, ArrayList<Integer> al) {

        al.add(node);

        // If destination reached
        if(node == dest) {
            ans.add(new ArrayList<>(al));
            al.remove(al.size() - 1);
            return;
        }

        // Visit all neighbours
        for(int i : adj.get(node)) {
            dfs2(i, adj, dest, al);
        }

        // Backtracking
        al.remove(al.size() - 1);
    }
}