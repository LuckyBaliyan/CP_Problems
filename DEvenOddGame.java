import java.io.*;
import java.util.*;

public class DEvenOddGame {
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

        Long [] scores = new Long [n];

        for(int i = 0; i < n; i++)scores[i] = nextLong();

        //the most obvious intuition rn is to not let other's pick greater

        //--> 2 possible scenarios
        //--> for a player 
        //--> 1.curre elem of req parity an max add to score 
        //--> 2. curr elem is max but not of req parity skip it not let others to add that to their score.

        Arrays.sort(scores, Collections.reverseOrder()); //sort in desc 


        //--> [5, 2, 7, 3] --> [7, 5, 3, 2]
        //--> alic --> 7 scA: 0
        //--> bob --> 5 scB : 5
        //--> alic --> 3 scA: 0
        //--> bob --> 2 scB: 9

        long alic = 0;
        long bob = 0;

        boolean isAlice = true;

        for(int i = 0; i < n; i++){
            if(!isAlice){
               bob += (scores[i] % 2 == 1) ? scores[i] : 0;
            }
            else{
                alic += (scores[i] % 2 == 0) ? scores[i] : 0;
            }

            isAlice = !isAlice;
        }

        if(alic > bob){
            out.println("Alice");
        }
        else if(alic == bob){
            out.println("Tie");
        }
        else out.println("Bob");
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}