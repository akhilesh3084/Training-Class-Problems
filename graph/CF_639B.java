//Bear and Forgotten Tree 3
import java.util.*;
public class CF_639B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int h = sc.nextInt();

        if(h>d || d>2*h){
            System.out.println(-1);
            return;
        }

        if (h == 1 && d == 1 && n > 2) {
            System.out.println(-1);
            return;
        }

        ArrayList<int[]> edges = new ArrayList<>();
        int curr = 2;

        int last = 1;
        for(int i=1; i<=h; i++){
            edges.add(new int[] {last, curr});
            last = curr;
            curr++;
        }

        
        last = 1;
        for(int i=1; i<=(d-h); i++){
            edges.add(new int[] {last, curr});
            last = curr;
            curr++;
        }
        
        if(d-h == 0){
            while(curr<=n){
                edges.add(new int[]{2, curr});
                curr++;
            }
        } else {
            while(curr<=n){
                edges.add(new int[]{1, curr});
                curr++;
            }
        }

        for(int[] e : edges){
            System.out.println(e[0] + " " + e[1]);
        }
     }
}
