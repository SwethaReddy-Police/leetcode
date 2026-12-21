class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {

        int m = maze.length;
        int n = maze[0].length;

        Queue<int[]> q = new LinkedList<>();

        boolean vis[][] = new boolean[m][n];

        q.add(new int[]{entrance[0], entrance[1], 0});
        vis[entrance[0]][entrance[1]] = true;

        int dr[] = {-1, 0, 1, 0};
        int dc[] = {0, 1, 0, -1};

        while(!q.isEmpty()) {

            int curr[] = q.poll();

            int r = curr[0];
            int c = curr[1];
            int steps = curr[2];

            for(int i = 0; i < 4; i++) {

                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n &&
                   maze[nr][nc] == '.' && !vis[nr][nc]) {

                    if(nr == 0 || nr == m-1 || nc == 0 || nc == n-1) {
                        return steps + 1;
                    }

                    vis[nr][nc] = true;

                    q.add(new int[]{nr, nc, steps + 1});
                }
            }
        }

        return -1;
    }
}