import java.util.*;
public class HighScore_CSES {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] edges = new int[m][3];
        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            edges[i] = new int[]{u, v, w};
        }

        long d[] = new long[n+1];
        Arrays.fill(d, Long.MIN_VALUE);
        d[1] = 0;

        boolean isChanged[] = new boolean[n+1];

        for(int i=0; i<n; i++){
            for(int[] e : edges){
                int u = e[0];
                int v = e[1];
                int w = e[2];
                if(d[u] != Long.MIN_VALUE && d[v] < d[u] + w){
                    if(i == n-1){
                        isChanged[v] = true;
                    }
                    d[v] = d[u] + w;
                }
            }
        }
        
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
        }

        boolean[] visited = new boolean[n+1];
        Queue<Integer> q = new LinkedList<>();
        for(int i=1; i<=n; i++){
            if(isChanged[i]){
                q.add(i);
                visited[i] = true;
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            if(node == n){
                System.out.println(-1);
                return;
            }
            for(int neigh : adj.get(node)){
                if(!visited[neigh]){
                    visited[neigh] = true;
                    q.add(neigh);
                }
            }
        }


        System.out.println(d[n]);
    }
}
