class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public static void dfs(int i,int j,int[][] land,int[] b){
        if(i<0 || i>=land.length || j<0 || j>=land[0].length|| land[i][j] == 0){
            return ;
        }
        land[i][j] = 0;
        b[0] = Math.min(b[0],i);
        b[1] = Math.min(b[1],j);
        b[2] = Math.max(b[2],i);
        b[3] = Math.max(b[3],j);
        dfs(i,j+1,land,b);
        dfs(i,j-1,land,b);
        dfs(i+1,j,land,b);
        dfs(i-1,j,land,b);
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j] == 1){
                    int[] boundary = {Integer.MAX_VALUE, Integer.MAX_VALUE,
                  Integer.MIN_VALUE, Integer.MIN_VALUE};
                    dfs(i,j,land,boundary);
                    List<Integer> li = new ArrayList<>();
                    li.add(boundary[0]);
                    li.add(boundary[1]);
                    li.add(boundary[2]);
                    li.add(boundary[3]);
                    res.add(li);
                }
            }
        }
        int[][] ans = new int[res.size()][4];
        for(int i=0;i<res.size();i++){
            for(int j=0;j<4;j++){
                ans[i][j] = res.get(i).get(j);
            }
        }
        return ans;
    }
}