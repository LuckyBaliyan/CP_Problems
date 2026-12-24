
import java.io.*;
import java.util.*;

public class AQuietHourAlarm {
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
        long a = nextLong();
        long d = nextLong();
        long l = nextLong();
        long r = nextLong();
        long k = nextLong();

        if (a >= l && a <= r) {
            a = r + 1;
        }

        for (int i = 1; i < k; i++) {
            a += d;

            if (a >= l && a <= r) {
                a = r + 1;
            }
        }

        out.println(a);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}
