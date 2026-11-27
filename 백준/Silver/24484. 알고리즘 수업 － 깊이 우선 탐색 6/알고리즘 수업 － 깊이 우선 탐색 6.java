import java.io.*;
import java.util.*;


public class Main {

    public static int N,M,R;
    public static ArrayList<Integer>[] edges;
    public static int[] d;
    public static int[] t;
    public static int cnt=0;
    public static void main(String[] args) throws IOException {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st=new StringTokenizer(br.readLine());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());
        R=Integer.parseInt(st.nextToken());

        edges=new ArrayList[N+1];
        d=new int[N+1];
        t=new int[N+1];

        for(int i=1;i<=N;i++){
            edges[i]=new ArrayList<Integer>();
            d[i]=-1;
        }

        for(int i=0;i<M;i++){

            st=new StringTokenizer(br.readLine());
            int A=Integer.parseInt(st.nextToken());
            int B=Integer.parseInt(st.nextToken());

            edges[A].add(B);
            edges[B].add(A);
        }

        for(int i=1;i<=N;i++){
            edges[i].sort(Comparator.reverseOrder());
        }

        d[R]=0;
        t[R]=0;
        long answer=0;

        dfs(R,0);

        for(int i=1;i<=N;i++){
            answer+=(long)d[i]*t[i];
        }
        System.out.println(answer);

    }

    public static void dfs(int p, int depth){

        t[p]=++cnt;
        d[p]=depth;

        for(Integer next:edges[p]){
            if(d[next]==-1){
                dfs(next,depth+1);
            }
        }
    }
}