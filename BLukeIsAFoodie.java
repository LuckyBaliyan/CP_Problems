import java.io.*;
import java.util.*;

public class BLukeIsAFoodie {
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
        long n = nextLong();
        long x = nextLong();

        long [] p = new long [(int) n];

        for(int i = 0; i < n; i++)p[i] = nextLong();

        //Intutuion: - 
        // for a v to be satisfy for a pile it must fall in the range of
        // --> [ai - x, ai + x] for a continues segment
        // --> min Chnages when 2 segments are overlapped that is a good case for us 1 chnage can handle both
        // --> create segments on the basis of [ai - x, ai + x] and coutn the un-overallpaed segments

        long [][] segments = new long [(int) n][2];

        for(int i = 0; i < n; i++){
            segments[i][0] = p[i] - x;
            segments[i][1] = p[i] + x;
        }

        //initial segment
        long l = segments[0][0];
        long r = segments[0][1];

        long ans = 0;

        for(int i = 1; i < n; i++){

            //case1: if l1 < l2 and r1 < r2 so segment ith is ahead of prev so un-overlapped
            l = Math.max(l, segments[i][0]);
            r = Math.min(r, segments[i][1]);

            if(l > r){
                ans++;

                l = segments[i][0];
                r = segments[i][1];
            }
        }

        out.println(ans);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}