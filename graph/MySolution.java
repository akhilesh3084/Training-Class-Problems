import java.io.*;
import java.util.*;
public class MySolution {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] first = br.readLine().split(" ");
        int n = Integer.parseInt(first[0]);
        int m = Integer.parseInt(first[1]);

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<m; i++){
            String[] parts = br.readLine().split(" ");
            int a = Integer.parseInt(parts[0]) - 1;
            int b = Integer.parseInt(parts[1]) - 1;
            
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        int[] visited = new int[n];
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        
        for(int i=0; i<n; i++){
            ArrayList<Integer> ans = new ArrayList<>();
            if(visited[i] == 0){
                if(dfs(i, adj, visited, parent, ans)){
                    // System.out.println(ans.size());
                    // for (Integer p : ans) {
                    //     System.out.print(p+1 + " ");
                    // }
                    int count = 0;
                    int last = ans.get(ans.size()-1);
                    for(int x=ans.size()-1; x>=0; x--){
                        count++;
                        if(x != ans.size()-1 && ans.get(x) == last){
                            break;
                        }
                    }

                    System.out.println(count);

                    for(int x=ans.size()-1; x>=0; x--){
                        System.out.print(ans.get(x)+1 + " ");
                        if(x != ans.size()-1 && ans.get(x) == last){
                            break;
                        }
                    }
                    return;
                }
            }
        }

        System.out.println("IMPOSSIBLE");
    }

    private static boolean dfs(int st, ArrayList<ArrayList<Integer>> adj, int[] visited, int[] parent, ArrayList<Integer> ans){
        visited[st] = 1;
        ans.add(st);

        for(int node : adj.get(st)){
            if(node == parent[st]) continue;

            if(visited[node] == 0){
                parent[node] = st;
                if(dfs(node, adj, visited, parent, ans)){
                    // ans.add(node);
                    return true;
                }
            } else {
                ans.add(node);
                return true;
            }
        }

        ans.remove(ans.size()-1);
        return false;
    }
}