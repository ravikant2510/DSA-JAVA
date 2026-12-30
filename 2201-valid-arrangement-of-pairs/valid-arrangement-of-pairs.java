class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        HashMap<Integer,Integer> inDegr = new HashMap<>();
        HashMap<Integer,Integer> outDegre = new HashMap<>();

        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];

            inDegr.put(v, inDegr.getOrDefault(v, 0) + 1);
            outDegre.put(u, outDegre.getOrDefault(u, 0) + 1);

            adj.putIfAbsent(u, new ArrayList<>());
            adj.get(u).add(v);
        }

        int startNode = pairs[0][0];

        for(Integer key : outDegre.keySet()) {
            int val1 = inDegr.getOrDefault(key, 0);
            int val2 = outDegre.get(key);

            if(val2 - val1 == 1) {
                startNode = key;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        st.push(startNode);

        while(!st.isEmpty()) {
            int curr = st.peek();

            if(adj.containsKey(curr) && !adj.get(curr).isEmpty()) {
                int nbr = adj.get(curr).get(adj.get(curr).size() - 1);

                st.push(nbr);
                adj.get(curr).remove(adj.get(curr).size() - 1);

            } else {
                path.add(curr);
                st.pop();
            }
        }

        Collections.reverse(path);

        for(int i = 0; i < n; i++) {
            pairs[i][0] = path.get(i);
            pairs[i][1] = path.get(i + 1);
        }

        return pairs;
    }
}