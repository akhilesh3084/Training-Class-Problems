import java.io.*;
import java.util.*;
public class Road_Reparation_CSES {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] visited = new boolean[n+1];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        long cost = 0;

        visited[1] = true;

        for(int[] e : adj.get(1)){
            pq.add(new int[]{1, e[0], e[1]});
        }

        int edgesUsed = 0;
        while(!pq.isEmpty() && edgesUsed<n-1){
            int[] curr = pq.poll();
            int v = curr[1];
            int w = curr[2];

            if(visited[v]) continue;

            visited[v] = true;
            cost += w;
            edgesUsed++;

            for(int[] next : adj.get(v)){
                if(!visited[next[0]]){
                    pq.add(new int[]{v, next[0], next[1]});
                }
            }
        }

        if(edgesUsed == n-1){
            System.out.println(cost);
        } else {
            System.out.println("IMPOSSIBLE");
        }
        

        

    }
}
