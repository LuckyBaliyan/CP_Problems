import java.io.*;
import java.util.*;

public class C101 {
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
        
        long [] arr = new long [n];

        for(int i = 0; i < n; i++)arr[i] = nextLong();

        //find and alter the left and rightmost first accorences of -1's 
        // or if we have 1s that's also good
        boolean is1 = false;
        
        //set the leftmost 1 
        for(int i = 0; i < n; i++){
            if(arr[i] == -1 || arr[i] == 1){
                arr[i] = 1;
                break;
            }
        }
        
        //set the rightmost 1
        for(int i = n - 1; i >= 0; i--){
            if(arr[i] == -1 || arr[i] == 1){
                arr[i] = 1;
                break;
            }
        }

        for(int i = 0; i < n; i++){
            if(arr[i] == -1){
                if(is1)arr[i] = 0; // if there's a one ther's no point to start a new seq
                else arr[i] = 1; // if no 1 is on left start new sequnce of 10001
            }

            is1 = (arr[i] == 1) || is1;
        }

        for(long a : arr)out.print(a + " ");
        out.println();
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}