import java.io.*;
import java.util.*;

public class Main {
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
        int l = nextInt();
        int a = nextInt();
        int b = nextInt();

        int [] sb = new int [l];
        int [] bb = new int [l];

        int ans = 0;

        for(int i = 0; i < l; i++){
            int idx = (i * a) % l;

            if(sb[idx] > 0)break;

            sb[idx]++;
        }

        for(int i = 0; i < l; i++){
            int idx = (i * b) % l;

            if(bb[idx] == 0 && sb[idx] == 1)ans++;
            else if (bb[idx] > 0)break;

            bb[idx]++;
        }

        out.println(ans);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}