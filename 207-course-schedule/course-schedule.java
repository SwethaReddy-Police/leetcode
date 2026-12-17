import java.util.*;

class Solution {

    boolean dfs(int node, ArrayList<ArrayList<Integer>> adj,
                int[] vis, int[] pathVis) {

        vis[node] = 1;
        pathVis[node] = 1;

        for (int it : adj.get(node)) {

            if (vis[it] == 0) {
                if (dfs(it, adj, vis, pathVis)) {
                    return true;
                }
            }
            else if (pathVis[it] == 1) {
                return true;
            }
        }

        pathVis[node] = 0;
        return false;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Create directed edges
        for (int[] p : prerequisites) {
            adj.get(p[1]).add(p[0]);
        }

        int[] vis = new int[numCourses];
        int[] pathVis = new int[numCourses];

        // Check every course
        for (int i = 0; i < numCourses; i++) {

            if (vis[i] == 0) {
                if (dfs(i, adj, vis, pathVis)) {
                    return false;
                }
            }
        }

        return true;
    }
}