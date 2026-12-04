class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count =0;
        boolean visited[] = new boolean[n];
        for (int i=0;i<n;i++){
            if(!visited[i]){
                dfs(visited,isConnected,i);
                count+=1;
            }
        }
        return count;
    }
    public static void dfs(boolean[] visited,int[][] isConnected,int i){
        visited[i] = true;
        for(int j=0;j<isConnected.length;j++){
            if(isConnected[i][j]==1 && !visited[j]){
                dfs(visited,isConnected,j);
            }
        }
    }
}