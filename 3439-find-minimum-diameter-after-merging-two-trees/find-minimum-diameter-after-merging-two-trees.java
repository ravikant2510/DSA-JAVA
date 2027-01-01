class Solution {
    private int[] Bfs(int v, ArrayList<ArrayList<Integer>> adj, int u) {
        boolean[] visited = new boolean[v+1];
        visited[u] = true;
        Queue<Integer> qu = new LinkedList<>();
        qu.add(u);
        Integer node =-1;
        int distance =0;
        while(!qu.isEmpty()) {
            int size = qu.size();
            for(int i=0;i<size;i++) {
                node = qu.poll();
                for(Integer it:adj.get(node)) {
                    if(!visited[it]) {
                        visited[it] = true;
                         qu.add(it);
                }
                }
            }
            distance++;
        }
        return new int[]{node,distance-1};
    }
    public int minimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        ArrayList<ArrayList<Integer>> adj2 = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj1 = new ArrayList<>();

        int n1 =edges1.length;
        int n2 = edges2.length;

        for(int i =0;i<=n1;i++) {
            adj1.add(new ArrayList<>());
        }
        for(int i =0;i<=n2;i++) {
            adj2.add(new ArrayList<>());
        }
        for(int i=0;i<n1;i++) {
            int u = edges1[i][0];
            int v = edges1[i][1];
            adj1.get(u).add(v);
            adj1.get(v).add(u);
        }
        for(int i=0;i<n2;i++) {
            int u = edges2[i][0];
            int v = edges2[i][1];
            adj2.get(u).add(v);
            adj2.get(v).add(u);
        }
        int start1 = n1 == 0 ? 0 : edges1[0][0];
        int start2 = n2 == 0 ? 0 : edges2[0][0];
        int[] rs1a = Bfs(n1,adj1,start1);
        int[] rs1b = Bfs(n1,adj1,rs1a[0]);

        int[] rs2a = Bfs(n2,adj2,start2);
        int[] rs2b = Bfs(n2,adj2,rs2a[0]);
        
        int maxDiameter = Math.max(rs1b[1],rs2b[1]);
        int result =Math.max(maxDiameter,(rs1b[1]+1)/2 + (rs2b[1]+1)/2 +1);
        
        return result;




    }
}