import java.io.*;
import java.util.*;

public class BStrangeMachine {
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
        int q = nextInt();

        String s = next();
        int cntb = 0;

        cntb = s.contains("B") ? 1 : 0;

        long [] ai = new long[q];

        for(int i = 0; i < q; i++){
            ai[i] = nextLong();
        }

        long time;

        for(long a: ai){
            if(cntb == 0){
                out.println(a);
                continue;
            }
            else{
                int i = 0;
                time = 0;
                while(a > 0){
                    char type = s.charAt(i % n);
    
                    if(type == 'A'){
                        a--;
                    }
                    else a /= 2;
    
                    i = (i + 1) % n;
                    time++;
                }
            }
           
            out.println(time);
        }

    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}