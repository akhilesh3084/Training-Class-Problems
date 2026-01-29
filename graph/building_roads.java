import java.util.*;

public class building_roads {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i<m; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        int[] visited = new int[n+1];
        ArrayList<Integer> result = new ArrayList<>();

        for(int i=1; i<=n; i++){
            if(visited[i] == 0){
                int start = i;
                BFS(adj, visited, start, m, n);
                result.add(start);
            }
        }

        System.out.println(result.size()-1);
        for(int i=0; i<result.size()-1; i++){
            System.out.println(result.get(i) + " " + result.get(i+1));
        }
    }

    public static void BFS(ArrayList<ArrayList<Integer>> adj, int[] visited, int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);

        while(!q.isEmpty()){
            int city = q.poll();
            
            if(visited[city] == 0){
                visited[city] = 1;
                for(Integer i : adj.get(city)){
                    if(visited[i] == 0){
                        q.add(i);
                    }
                }
            }
        }
    }
}
