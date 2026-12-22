import java.io.*;
import java.util.*;

public class ATiredKnights {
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
        long ans = 0;

        for (int i = 0; i < n; i++) {
            long a = nextLong();
            int cost = (i == 0 || i == n - 1) ? 1 : 2;
            ans = Math.max(ans, a - cost);
        }

        out.println(ans);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}