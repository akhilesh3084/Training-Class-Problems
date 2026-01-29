import java.io.*;

public class foxAndTwoDots {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] first = br.readLine().split(" ");
        int n = Integer.parseInt(first[0]);
        int m = Integer.parseInt(first[1]);

        char[][] grid = new char[n][m];
        for(int i=0; i<n; i++){
            String line = br.readLine();
            for(int j=0; j<m; j++){
                grid[i][j] = line.charAt(j);
            }
        }

        // System.out.println("n = " + n + ", m = " + m);
        // for(int i = 0; i < n; i++){
        //     for(int j = 0; j < m; j++){
        //         System.out.print(grid[i][j]);
        //     }
        //     System.out.println();
        // }
        
        int[][] directions = {
            {-1,0}, {1,0}, {0,-1}, {0,1}
        };

        int[][] visited = new int[n][m];

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(visited[i][j] == 0){
                    if(dfs(grid, i, j, visited, -1, -1, directions)){
                        System.out.println("Yes");
                        return;
                    }
                }
            }
        }

        System.out.println("No");
    }

    private static boolean dfs(char[][] grid, int r, int c, int[][] visited, int pr, int pc, int[][] directions){
        int n = grid.length;
        int m = grid[0].length;

        visited[r][c] = 1;

        for(int[] d : directions){
            int nr = r + d[0];
            int nc = c + d[1];

            if(nr<0 || nr>=n || nc<0 || nc>=m || grid[nr][nc] != grid[r][c]) continue;

            if(visited[nr][nc] == 0){
                visited[nr][nc] = 1;
                if(dfs(grid, nr, nc, visited, r, c, directions)) return true;
            } else if(!(nr == pr && nc== pc)){
                return true;
            }
        }

        return false;
    }
}
