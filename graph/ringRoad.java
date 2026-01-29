import java.util.*;
public class ringRoad {
    static int cost = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        int totalSum = 0;
        for(int i=1; i<=n; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int c = sc.nextInt();

            adj.get(u).add(new int[]{v, 0});
            adj.get(v).add(new int[]{u, c});

            totalSum += c;
        }

        int[] firstEdge = adj.get(1).get(0);
        int nextNode = firstEdge[0];
        int nextCost = firstEdge[1];

        cost += nextCost;
        
        dfs(adj, nextNode, 1);

        int minCost = Math.min(cost, totalSum-cost);
        System.out.print(minCost);
    }

    private static void dfs (ArrayList<ArrayList<int[]>> adj, int node, int p){
        for(int[] edge : adj.get(node)){
            int next = edge[0];
            int c = edge[1];

            if(next != p){
                cost += c;
                if(next == 1) return;

                dfs(adj, next, node);
                return;
            }
        }
    }
}
