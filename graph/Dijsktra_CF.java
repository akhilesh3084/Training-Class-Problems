import java.util.*;
public class Dijsktra_CF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        int[] distance = new int[n+1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[1] = 0;
        boolean[] isFinalised = new boolean[n+1];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> (a[1] - b[1]));
        pq.add(new int[] {1, 0});

        int[] parent = new int[n+1];
        parent[1] = 0;

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int dist = curr[1];

            if(isFinalised[node]) continue;
            if(dist > distance[node]) continue;

            isFinalised[node] = true;

            for(int[] neigh : adj.get(node)){
                int v = neigh[0];
                int w = neigh[1];

                if(!isFinalised[v] && distance[v] > distance[node] + w){
                    distance[v] = distance[node] + w;
                    pq.add(new int[] {v, distance[v]});
                    parent[v] = node;
                }
            }
        }

        if (distance[n] == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            ArrayList<Integer> path = new ArrayList<>();

            for (int v = n; v != 0; v = parent[v]) {
                path.add(v);
                if (v == 1) break;
            }

            Collections.reverse(path);

            for (int x : path) {
                System.out.print(x + " ");
            }
        }
        
    }
}
