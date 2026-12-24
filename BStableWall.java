import java.io.*;
import java.util.*;

public class BStableWall {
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
        //--> REINDEER NORTH POLE THE GABRU
    
        //--> 24 DEC KI RAAT NU

        //--> SANTA BABAEYA MENU BAKSHO SEVA EK VAARI ME PURE SAAL KRU 25 Dec DI TYAARI...

        
        int n = nextInt();
        int m = nextInt();
        String[] s = new String[n];

        for (int i = 0; i < n; i++) {
            s[i] = next();
        }

        // check for every pair of layers
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                boolean onlyFirst = false;
                boolean onlySecond = false;

                for (int c = 0; c < m; c++) {
                    char a = s[i].charAt(c);
                    char b = s[j].charAt(c);
                     
                    //--> # .
                    //--> . # 
                    //--> This pattern will cause the problem
                    if (a == '#' && b == '.') onlyFirst = true;
                    if (a == '.' && b == '#') onlySecond = true;
                }

                if (onlyFirst && onlySecond) {
                    out.println("NO");
                    return;
                }
            }
        }

        out.println("YES");
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}