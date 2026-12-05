class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i =0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        boolean []visited = new boolean[n];
        return dfs(source,adj,destination,visited);
    }
    public boolean dfs(int s,ArrayList<ArrayList<Integer>>adj,int d,boolean []visited){
        visited[s]=true;
        if (s==d) return true;
        for(int i=0;i<adj.get(s).size();i++){
            int c = adj.get(s).get(i);
            if(!visited[c]){
                if(dfs(c,adj,d,visited)) return true;
            }
        }
        return false;
    }
}