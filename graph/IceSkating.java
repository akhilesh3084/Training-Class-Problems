import java.util.*;
public class IceSkating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] x = new int[n];
        int[] y = new int[n];

        for(int i=0; i<n; i++){
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(x[i] == x[j] || y[i] == y[j]){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        int count = 0;
        int[] visited = new int[n];
        for(int i=0; i<n; i++){
            if(visited[i] == 0){
                bfs(visited, adj, i);
                count++;
            }
        }

        System.out.print(count-1);
    }

    private static void bfs(int[] visited, ArrayList<ArrayList<Integer>> adj, int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] = 1;

        while(!q.isEmpty()){
            int node = q.poll();
            for(int neigh : adj.get(node)){
                if(visited[neigh] == 0){
                    visited[neigh] = 1;
                    q.add(neigh);
                }
            }
        }
    }
}
