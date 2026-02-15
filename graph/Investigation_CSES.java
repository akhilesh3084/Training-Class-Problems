import java.io.*;
import java.util.*;
public class Investigation_CSES {
    static long MOD = (long) 1e9 + 7;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<m; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            adj.get(u).add(new int[] {v, w});
        }

        long[] dist = new long[n+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[1] = 0;

        long[] ways = new long[n+1];
        ways[1] = 1;

        int[] minFlights = new int[n+1];
        // minFlights[1] = 0;
        int[] maxFlights = new int[n+1];
        // maxFlights[1] = 0; 

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[]{1, 0});

        while(!pq.isEmpty()){
            long[] curr = pq.poll();
            int u = (int) curr[0];
            long d = curr[1];

            if(d > dist[u]) continue;

            for(int[] neigh : adj.get(u)){
                int v = neigh[0], w = neigh[1];

                if(dist[v] > d + w){
                    dist[v] = d + w;

                    ways[v] = ways[u] % MOD;
                    minFlights[v] = minFlights[u] + 1;
                    maxFlights[v] = maxFlights[u] + 1;
                    pq.offer(new long[]{v, dist[v]});
                } else if(dist[v] == d + w){
                    ways[v] = (ways[u] + ways[v]) % MOD;
                    minFlights[v] = Math.min(minFlights[v], minFlights[u] + 1);
                    maxFlights[v] = Math.max(maxFlights[v], maxFlights[u] + 1);
                }
            }
        }

        System.out.print(dist[n] + " " + ways[n] + " " + minFlights[n] + " " + maxFlights[n]);
    }
}
