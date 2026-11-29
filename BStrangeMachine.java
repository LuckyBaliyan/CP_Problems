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

    public static int lb(int [] arr, int pos){
        int l = 0;
        int r = arr.length - 1;
        int ans = -1;

        while(l <= r){
            int mid = l + (r - l) / 2;
            
            if(arr[mid] >= pos){
                ans = mid;
                r = mid - 1;
            }
            else l = mid + 1;
        }

        return ans;
    }

    static void solve() throws IOException {
        int n = nextInt();
        int q = nextInt();

        String s = next();

        long [] ai = new long[q];

        for(int i = 0; i < q; i++){
            ai[i] = nextLong();
        }

      /* int cntb = 0;

        cntb = s.contains("B") ? 1 : 0;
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
        */  
         

        // BAAABAB 
        // so there are some B's at [0, 4, 6]
        // to avoid counting a try to get all a's in middle in one go
        // that's bs came use lb at [0, 4, 6] b pos '
        // now currPos is at 0 and from lb = nextB at 4
        // so we get no of A using nextB - currPos = d
        // and a -= d in 0(log sizeofBs) for a = a - 1 work

        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == 'B')list.add(i);
        }
        
        int sz = list.size();
        int [] B = new int [sz];
        int k = 0;

        for(int i = 0; i < sz; i++)B[k++] = list.get(i);

        for(long a : ai){
            if(sz == 0){
                out.println(a);
                continue;
            }
            else{
                int pos = 0;
                long time = 0;

                while(a > 0){
                    int idx = lb(B, pos);
                    
                    //if not found warp around to the first B
                    if(idx == - 1){
                        idx = 0;
                    }

                    int nextB = B[idx];

                    long d;

                    if(nextB >= pos){
                        d = nextB - pos;
                    }
                    else d = n - pos + nextB;
                    
                    //we have finished already before reaching B
                    if(a <= d){
                        time += a;
                        break;
                    }

                    //skip the a in btw
                    a -= d;
                    time += d;

                    //opr for curr B
                    a /= 2;
                    time++;

                    pos = (nextB + 1) % n;
                }

                out.println(time);
            }
        }

    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}