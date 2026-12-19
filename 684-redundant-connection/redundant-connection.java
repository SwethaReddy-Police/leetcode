class Solution {
    int[] parent;
     int find(int x) {
        if(x==parent[x])    return x;
        return find(parent[x]);
       
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        parent=new int[n+1];
        int ans=-1;
        for(int i=1;i<=n;i++){
            parent[i]=i;
        }
        for(int i=0;i<n;i++){
            
            int x=edges[i][0];
            int y=edges[i][1];
            int rootx=find(x);
            int rooty=find(y);
            if(rootx!=rooty)    parent[rootx]=y;
            else ans=i;
        }
        return edges[ans];
    }
}