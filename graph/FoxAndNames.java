import java.io.*;
import java.util.*;
public class FoxAndNames {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String inputLine = br.readLine();
        int n = Integer.parseInt(inputLine);

        String[] names = new String[n];
        for(int i=0; i<n; i++){
            names[i] = br.readLine();
        }

        int[] indegree = new int[26];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<26; i++){
            adj.add(new ArrayList<>());
        }
        
        for(int i=0; i<n-1; i++){
            String s1 = names[i];
            String s2 = names[i+1];
            
            int len = Math.min(s1.length(), s2.length());
            boolean found = false;
            for(int j=0; j<len; j++){
                if(s1.charAt(j) != s2.charAt(j)){
                    adj.get(s1.charAt(j) - 'a').add(s2.charAt(j) - 'a');
                    indegree[s2.charAt(j) - 'a']++;
                    found = true;
                    break;
                }
            }

            if(!found && (s1.length() > s2.length())){
                System.out.println("Impossible");
                return;
            }
        }

        StringBuilder sb = new StringBuilder();

        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<26; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            sb.append((char)(node + 'a'));

            for(int neigh : adj.get(node)){
                indegree[neigh]--;
                if(indegree[neigh] == 0){
                    q.add(neigh);
                }
            }
        }
        
        if (sb.length() < 26) {
            System.out.println("Impossible");
            return;
        }

        System.out.println(sb.toString());
    }

}
