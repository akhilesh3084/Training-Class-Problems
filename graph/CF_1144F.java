//Graph without long directed paths
import java.util.*;
public class CF_1144F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        
        int[] U = new int[m];
        int[] V = new int[m];

        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            U[i] = u;
            V[i] = v;

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] color = new int[n+1];
        Arrays.fill(color, -1);
        
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        color[1] = 0;

        while(!q.isEmpty()){
            int node = q.poll();

            for(int neigh : adj.get(node)){
                if(color[neigh] == -1){
                    color[neigh] = 1- color[node];
                    q.add(neigh);
                } else if (color[node] == color[neigh]){
                    System.out.println("No");
                    return;
                }
            }
        }
        
        System.out.println("Yes");
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<m; i++){
            int u = U[i];
            int v = V[i];

            if(color[u] == 0 && color[v] == 1){
                sb.append('0');
            } else {
                sb.append('1');
            }
        }

        System.out.println(sb.toString());
    }
}
