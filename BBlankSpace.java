import java.io.*;
import java.util.*;

public class BBlankSpace{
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
        long seq = 0;
        long ans = 0;

        while(n-->0){
            long b = nextLong();

            if(b == 1){
                ans = Math.max(ans, seq);
                seq = 0;
            }
            else if(b == 0) seq++;
        }

        out.println(Math.max(ans,seq));
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}