class Solution {
    boolean vis[];
    public int findCircleNum(int[][] arr) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int n = arr.length;
        vis = new boolean[n];
        for(int i = 0; i < n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for(int j = 0; j < n; j++) {
                if(arr[i][j] == 1 && i != j) {
                    temp.add(j);
                }
            }
            adj.add(temp);
        }
        int count = 0;
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                count++;
                dfs(i, adj);
            }
        }
        return count;
    }
    void dfs(int node, ArrayList<ArrayList<Integer>> adj) {
        if(vis[node]) return;
        vis[node] = true;
        for(int i : adj.get(node)) {
            if(!vis[i]) {
                dfs(i, adj);
            }
        }
    }
}