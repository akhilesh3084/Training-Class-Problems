import java.util.*;
public class CycleFinding_CSES {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
 
        int[][] edges = new int[m][3];
        long[] d= new long[n+1];
        Arrays.fill(d, 0L);
        // d[1] = 0;
 
        int[] parent = new int[n+1];
        Arrays.fill(parent, -1);
 
        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            
            edges[i] = new int[]{u, v, w};
            
        }
 
        int last = -1;
        for(int i=1; i<=n; i++){
            for(int[] e : edges){
                int u = e[0];
                int v = e[1];
                long w = e[2];
 
                if(d[v] > d[u] + w){
                    if(i == n){
                        last = v;
                    }
                    d[v] = d[u] + w;
                    parent[v] = u;
                }
            }
        }
        
        if(last == -1) {
            System.out.println("NO");
            return;            
        }
 
        ArrayList<Integer> cycle = new ArrayList<>();
        System.out.println("YES");
        int x = last;
        for(int i=0; i<n; i++){
            x= parent[x];
        }
 
        for(int curr = x; ; curr = parent[curr]){
            cycle.add(curr);
            if(curr == x && cycle.size()>1) break;
        }
 
        Collections.reverse(cycle);
 
        for(int i=0; i<cycle.size(); i++){
            System.out.print(cycle.get(i) + " ");
        }
    }
}
