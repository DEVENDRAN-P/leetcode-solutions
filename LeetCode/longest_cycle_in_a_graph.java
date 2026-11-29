// Longest Cycle in a Graph [Hard]
// https://leetcode.com/problems/longest-cycle-in-a-graph/

class Solution {
   static long ans = -1;

    public static void dfs(int node , int[] edges, int[] vis , int[] pathVis , List<Integer> path){
        vis[node] = 1;
        pathVis[node] = 1;
        path.add(node);

        int next = edges[node];

        if(next!=-1){
            if(vis[next]==0){
                dfs(next,edges,vis,pathVis,path);
            }
            else if(pathVis[next]==1){

                int si = path.size();
                long sum = 0;
                for(int i = si-1;i>=0;i--){
                    sum+=1;

                    if(path.get(i)==next){
                        break;
                    }
                }
                ans = Math.max(ans,sum);
            }
        }
        pathVis[node] = 0;
        path.remove(path.size()-1);
    }
    public int longestCycle(int[] edges) {
        int n = edges.length;
        int[] vis = new int[n];
        ans=-1;
        int[] pathVis = new int[n];
        List<Integer> path= new ArrayList<>();

        for(int i = 0;i<n;i++){
            if(vis[i]==0){
                dfs(i,edges,vis,pathVis,path);
            }
        }

        return (int)ans;
    }
}