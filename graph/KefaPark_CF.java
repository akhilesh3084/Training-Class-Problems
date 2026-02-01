import java.util.*;
public class KefaPark_CF {
    static int ans = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int hasCat[] = new int[n+1];
        for(int i=1; i<=n; i++){
            hasCat[i] = sc.nextInt();
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=1; i<n; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int cnt = 0;
        if(hasCat[1] == 1) cnt++;

        int[] visited = new int[n+1];
        visited[1] = 1;
        dfs(adj, hasCat, visited, m, 1, cnt);

        System.out.println(ans);
    }

    private static void dfs(ArrayList<ArrayList<Integer>> adj, int[] hasCat, int[] visited, int m, int start, int cnt){
        if(cnt>m){
            return;
        }

        if(start != 1 && adj.get(start).size() == 1){
            ans++;
            return;
        }

        for(int i:adj.get(start)){
            if(visited[i] == 0){
                visited[i] = 1;
                int newCnt = 0;
                if(hasCat[i] == 1) newCnt = cnt+1;
                dfs(adj, hasCat, visited, m, i, newCnt);
            }
        }
    } 
}
