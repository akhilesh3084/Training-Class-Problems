class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e : edges){
            int u=e[0], v=e[1], w = e[2];
            adj.get(u).add(new int[] {v, w});
            adj.get(v).add(new int[] {u, w});
        }

        int[][] distance = new int[n][n];
        for(int[] row : distance){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        boolean[][] isFinalised = new boolean[n][n];
        for(int src= 0; src<n; src++){
            distance[src][src] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
            pq.add(new int[]{src, src, distance[src][src]});

            while(!pq.isEmpty()){
                int curr[] = pq.poll();
                int i = curr[0];
                int j = curr[1];
                int dist = curr[2];

                if(isFinalised[i][j]) continue;
                if(dist > distance[i][j]) continue;

                for(int[] neigh : adj.get(i)){
                    int v = neigh[0];
                    int w = neigh[1];

                    if(!isFinalised[i][v] && distance[i][v] > distance[i][j] + w){
                        distance[i][v] = distance[i][j] + w;
                        pq.add(new int[] {i, v, distance[i][v]});
                    }
                }
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(distance[i][j] < distanceThreshold){
                    ans.get(i).add(j);
                }
            }
        }

        int count = Integer.MAX_VALUE;
        int ans = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            count = Math.min(count, adj.get(i).size());
        
            if(count > 1){
                for(int e : adj.get(i)){
                    ans = Math.max(e, ans);
                }
            }
        }

        return ans;
        
    }
}