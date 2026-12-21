import java.io.*;
import java.util.*;

public class AThreeIndices {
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

        int [] arr = new int[n];

        boolean ok = false;
        int i = -1;
        int j = -1;
        int k = -1;

        for(int it = 0; it < n; it++)arr[it] = nextInt();

        for(int it = 1; it < n - 1; it++){
            if(arr[it] > arr[it - 1] && arr[it] > arr[it + 1]){
                ok = true;
                i = it - 1;
                j = it;
                k = it + 1;
            }
        }

        if(!ok){
            out.println("NO");
            return;
        }
        
        out.println("YES");
        out.println((i + 1) + " " + (j + 1) + " " + (k + 1));
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}