import java.io.*;
import java.util.*;

public class BMonsters {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }

    static void solve() throws IOException {
        int n = nextInt();
        long k = nextLong();

        StringBuilder sb = new StringBuilder();

       /*  PriorityQueue<long[]> pq = new PriorityQueue<>((a, b)->{
            if(a[0] == b[0]) return Long.compare(a[1], b[1]);

            return  Long.compare(b[0], a[0]);
        });

        for(int i = 0; i < n; i++)pq.offer(new long [] {nextLong(), i});

        while(!pq.isEmpty()){
            long [] curr = pq.poll();

            if(curr[0] - k <= 0){
                sb.append(curr[1] + 1 + " ");
            }
            else pq.offer(new long [] {curr[0] - k, curr[1]});
        }
        */

        long [] arr = new long [n];
        
        for(int i = 0; i < n; i++)arr[i] = nextLong();

        long [][] remH = new long [n][2];
        
        //first via rem Health (health % k) then idx
        for(int i = 0; i < n; i++){
            remH[i][0] = arr[i] % k;
            remH[i][1] = i;
            
            //full damage cases
            //since the nature of this question to deal with monsters of maxHealth first
            //so we have to sort it dsc but in cases like 2 % 2 --> 0 wkt
            //2 will go first but since we are sorting it dsc so we fill the max possible value there
            //and if we are mod evry num with k so max value can't go par k so fill intentionally k at place of
            //monsters which are going to die first
            if(remH[i][0] == 0)remH[i][0] = k;
        }

        Arrays.sort(remH, (a, b)->{
            if(a[0] == b[0])return  Long.compare(a[1], b[1]);

            return  Long.compare(b[0], a[0]);
        });

        for(int i = 0; i < n; i++)sb.append(remH[i][1] + 1 + " ");

        out.println(sb.toString());
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}