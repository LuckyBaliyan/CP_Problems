import java.io.*;
import java.util.*;

public class BTheLastPiece {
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
        String s = next();

        int len = s.length();

        if(s.charAt(len - 1) == 'L'){
            out.println(-1);
            return;
        }

        long x = 1;

        for(int i = len - 1; i >= 0; i--){
            if(s.charAt(i) == 'S'){
                x = 2 * x + 1;
            }
            else x = x + 1;
        }

        out.println(x);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}