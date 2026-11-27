import java.io.*;
import java.util.*;

public class DUnexpectedPrecipitation {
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

        long [] x = new long [n];
        long [] y = new long [n];

        for (int i = 0; i < n; i++) x[i] = nextLong();
        for (int i = 0; i < n; i++) y[i] = nextLong();

        long [] dpL = new long [n + 1];
        long [] dpR = new long [n + 1];

        dpL[n] = dpR[n] = 0;

        for(int i = n - 1; i >= 0; i--){
            dpL[i] = Math.max(x[i] - y[i] + dpL[i + 1], dpR[i + 1]);
            dpR[i] = Math.min(y[i] - x[i] + dpR[i + 1], dpL[i + 1]);
        }

        if(dpL[0] == dpR[0]){
            out.println("Draw");
        }
        else if(dpL[0] - dpR[0] > 0)out.println("Sunny");
        else out.println("Aubrey");
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}