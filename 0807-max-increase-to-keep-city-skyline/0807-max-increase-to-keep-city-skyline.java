class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int n=grid.length;
        int[]r=new int[n];
        int[]c=new int[n];
        for(int i=0;i<n;i++){
            int max=Integer.MIN_VALUE;
            for(int j=0;j<n;j++){
                max=Math.max(grid[i][j],max);
            } 
            r[i]=max;
        }
    
    int k=0;
    while(k<n){
        int max=Integer.MIN_VALUE;
    for(int j=0;j<n;j++){
        max=Math.max(max,grid[j][k]);
    }
    c[k]=max;
    k++;
}
int ans=0;
for(int i=0;i<n;i++){
    for(int j=0;j<n;j++){
        int req=Math.min(r[i],c[j]);
        ans+=Math.abs(req-grid[i][j]);
    }
}
return ans;
}
}