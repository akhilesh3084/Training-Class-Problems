import java.util.*;

public class Party_CF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[n+1];

        for (int i = 1; i <= n; i++) {
            int p = sc.nextInt();
            if (p != -1) {
                adj.get(p).add(i);
                indegree[i]++;
            }
        }
        
        Queue<Integer> q = new LinkedList<>();

        for(int i=1; i<=n; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        int count = 0;

        while(!q.isEmpty()){
            int size = q.size();
            count++;

            for(int i=0; i<size; i++){
                int node = q.poll();
                for(int neigh : adj.get(node)){
                    indegree[neigh]--;
                    if(indegree[neigh] == 0){
                        q.add(neigh);
                    }
                }
            }
        }

        System.out.println(count);

    }
}
