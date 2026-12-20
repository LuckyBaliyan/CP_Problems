import java.io.*;
import java.util.*;

public class CDoubleEndedStrings {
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
        String a = next();
        String b = next();

        //--> aaancde , aabccdef
        // --> aa aa 

        //--> total chars --> len a + len b
        //--> lcs :---> longest comman string in a and b so
        //--> ans ==> total chars - 2 * lcs (deleting from both strings)
        
        int lcs = 0;

        int aLen = a.length();
        int bLen = b.length();

        int total = aLen + bLen;
        int lim = Math.min(aLen, bLen);

        //LCS : TEMPLATE SEC 62
        for(int len = 1; len <= lim; len++){
            for(int i = 0; i + len <= aLen; i++){
                for(int j = 0; j + len <= bLen; j++){

                    String lcsA = a.substring(i, i + len);
                    String lcsB = b.substring(j, j + len);

                    if(lcsA.equals(lcsB)){
                        lcs = Math.max(lcs, lcsA.length());
                    }
                }
            }
        }

        out.println(total - 2 * lcs);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}