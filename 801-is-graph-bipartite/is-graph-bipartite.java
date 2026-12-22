class Solution {
    public boolean isBipartite(int[][] graph) {

        int n = graph.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();

            for(int j = 0; j < graph[i].length; j++) {
                temp.add(graph[i][j]);
            }

            adj.add(temp);
        }

        int color[] = new int[n];

        for(int i = 0; i < n; i++) {
            color[i] = -1;
        }

        for(int i = 0; i < n; i++) {
            if(color[i] == -1) {
                if(check(i, adj, color) == false) {
                    return false;
                }
            }
        }

        return true;
    }

    boolean check(int start, ArrayList<ArrayList<Integer>> adj, int color[]) {

        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        color[start] = 0;

        while(!q.isEmpty()) {

            int node = q.poll();

            for(int i : adj.get(node)) {

                if(color[i] == -1) {
                    color[i] = 1 - color[node];
                    q.add(i);
                }
                else if(color[i] == color[node]) {
                    return false;
                }
            }
        }

        return true;
    }
}