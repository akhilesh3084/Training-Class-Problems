import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
public class DarkRoads_SPOJ {
    public static void main(String[] args) throws Exception {
        // Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            String line = br.readLine();
            if(line == null) break;

            StringTokenizer st = new StringTokenizer(line);
            int m = Integer.parseInt(st.nextToken());
            int n = Integer.parseInt(st.nextToken());

            if(m == 0 && n == 0) break;

            ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
            for(int i=0; i<m; i++){
                adj.add(new ArrayList<>());
            }

            long totalCost = 0;

            for(int i=0; i<n; i++){
                // int u = sc.nextInt(), v = sc.nextInt();
                // int w = sc.nextInt();

                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());

                adj.get(u).add(new int[]{v, w});
                adj.get(v).add(new int[]{u, w});
                totalCost += w;
            }

            boolean[] visited = new boolean[m];

            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->Integer.compare(a[2], b[2]));

            visited[0] = true;
            for(int[] e : adj.get(0)){
                // int v = e[0];
                // int w = e[1];
                pq.add(new int[]{0, e[0], e[1]});
            }

            int cost = 0;
            int edgesUsed = 0;

            while(!pq.isEmpty() && edgesUsed < m-1){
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
            
            System.out.println(totalCost - cost);
        }
    }

}
