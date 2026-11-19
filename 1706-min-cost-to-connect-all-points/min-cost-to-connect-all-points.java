class Solution {
    class pair{
        int first;
        int second;
        public pair(int first, int second) {
            this.first = first; // weight  // to use priorityQueue
            this.second = second; // node
        }
    }
    private int primsAlgo(ArrayList<ArrayList<pair>> adj) {
        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a.first, b.first)
        );
        pq.offer(new pair(0,0));
        boolean[] inMst = new boolean[adj.size()];
        int sum =0;
        while(!pq.isEmpty()) {
            pair pr = pq.poll();
            int node = pr.second;
            int weight = pr.first;

            if(inMst[node]) {
                continue;
            }
            inMst[node] = true;
            sum += weight;
            for(pair p1: adj.get(node)) {
                int nbr_node = p1.second;
                int nbr_weight = p1.first;
                if(!inMst[nbr_node]) {
                    pq.offer(new pair(nbr_weight,nbr_node));
                }
            }
        }
        return sum;

    }
    public int minCostConnectPoints(int[][] points) {
        ArrayList<ArrayList<pair>> adj = new ArrayList<>();
        int v = points.length;
        for(int i =0;i<v;i++) {
            adj.add(new ArrayList<>());
        }
        for(int i =0;i<v;i++) {
            for(int j=i+1;j<v;j++) {
                int x1 = points[i][0];
                int y1 = points[i][1];

                int x2 = points[j][0];
                int y2 = points[j][1];
                int d = Math.abs(x1-x2)+Math.abs(y2-y1);
                adj.get(i).add(new pair(d,j));
                adj.get(j).add(new pair(d,i));
                
            }
        }
        return primsAlgo(adj);
    }
}