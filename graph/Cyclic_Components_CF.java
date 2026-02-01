import java.util.*;
public class Cyclic_Components_CF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=1; i<=m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] visited = new int[n+1];

        int cnt = 0;
        for(int i=1; i<=n; i++){
            if(visited[i] == 0){
                ArrayList<Integer> nodes = new ArrayList<>();
                dfs(adj, visited,i, nodes);
                
                boolean isCycle = true;
                if(nodes.size()<3) isCycle = false;

                for(int node : nodes){
                    if(adj.get(node).size() != 2){
                        isCycle = false;
                        break;
                    }
                }

                if(isCycle) cnt++;
            }
        }

        System.out.println(cnt);
    }

    private static void dfs(ArrayList<ArrayList<Integer>> adj, int[] visited, int st, ArrayList<Integer> nodes){
        visited[st] = 1;
        nodes.add(st);
        
        for(int i : adj.get(st)){
            if(visited[i] == 0){
                dfs(adj, visited, i, nodes);
            }
        }        
    }
}
