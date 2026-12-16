class Solution {
    int count=0;
    // void find(int[][] grid,int i,int j){
    //     if(i<0 || j<0 || i>=grid.length || j>=grid[0].length)   return;
    //     if(grid[i][j]==2)   return;
    //     if(grid[i][j]==1)
    //         grid[i][j]=2;
        
    //     find(grid,i+1,j);
    //     find(grid,i,j+1);
    //     find(grid,i-1,j);
    //     find(grid,i,j-1);
    //     count++;
       
    // }
    public int orangesRotting(int[][] grid) {
        int fr=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2)
                 q.add(new int[]{i,j});
                 else if(grid[i][j]==1) fr++;
            }
        }
        if(fr==0)   return 0;
        if(q.isEmpty()) return -1;
        int[][] dir={{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int size=q.size();
           
            for(int i=0;i<size;i++){
                int[] a=q.poll();
                for(int dira[]: dir){
                    int newi=a[0]+dira[0];
                    int newj=a[1]+dira[1];
                    if(newi>=0 && newi<grid.length && newj>=0 && newj<grid[0].length && grid[newi][newj]==1){
                        grid[newi][newj]=2;
                        fr--;
                        q.offer(new int[] {newi,newj});
                    }
                }
            }
            
            count++;
        }
        if(fr>0)    return -1;
        // for(int i=0;i<grid.length;i++){
        //     for(int j=0;j<grid[0].length;j++){
        //         if(grid[i][j]==2){
        //             find(grid,i,j);
        //         }
        //     }
        // }

        return count-1;
    }
}