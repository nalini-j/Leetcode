class Solution {
    int findPath(int s1,int s2,int e1,int e2,int m,int n,int grid[][],int cnt){
        if(s1<0 || s2<0 || s1>=m || s2>=n || grid[s1][s2]==-1){
            return 0;
        }
        if(s1==e1 && s2==e2){
            if(cnt==0){
                return 1;
            }
            return 0;
        }
        int ans=0;
        grid[s1][s2]=-1;
        ans+=findPath(s1-1,s2,e1,e2,m,n,grid,cnt-1);
        ans+=findPath(s1,s2-1,e1,e2,m,n,grid,cnt-1);
        ans+=findPath(s1+1,s2,e1,e2,m,n,grid,cnt-1);
        ans+=findPath(s1,s2+1,e1,e2,m,n,grid,cnt-1);
        grid[s1][s2]=0;
        return ans;
    }
    public int uniquePathsIII(int[][] grid) {
        int s1=-1,s2=-1,e1=-1,e2=-1;
        int n=grid.length;
        int m=grid[0].length;
        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    s1=i;
                    s2=j;
                    cnt++;
                }
                else if(grid[i][j]==2){
                    e1=i;
                    e2=j;
                }
                else if(grid[i][j]==0){
                    cnt++;
                }
            }
        }
        return findPath(s1,s2,e1,e2,n,m,grid,cnt);
    }
}