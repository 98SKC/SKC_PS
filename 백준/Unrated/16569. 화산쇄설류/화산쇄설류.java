import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static int N,M,V,X,Y;
    public static int[][] map;
    public static boolean[][] bfs;
    public static int[][] time;
    public static int[] di=new int[]{0,1,0,-1};
    public static int[] dj=new int[]{1,0,-1,0};


    public static void main(String[] args) throws IOException {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());

        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());
        V=Integer.parseInt(st.nextToken());

        st=new StringTokenizer(br.readLine());
        X=Integer.parseInt(st.nextToken());
        Y=Integer.parseInt(st.nextToken());

        map=new int[M+1][N+1]; // 높이 지도
        bfs=new boolean[M+1][N+1]; // 이동 지도
        time=new int[M+1][N+1]; // 시간흐름에 따른 이동 가능 지도

        for(int i=1;i<=M;i++){
            st=new StringTokenizer(br.readLine());
            for(int j=1;j<=N;j++){
                map[i][j]=Integer.parseInt(st.nextToken());
                time[i][j]=Integer.MAX_VALUE;
            }
        }

        for(int i=0;i<V;i++){
            st=new StringTokenizer(br.readLine());
            int x=Integer.parseInt(st.nextToken());
            int y=Integer.parseInt(st.nextToken());
            int t=Integer.parseInt(st.nextToken());
            volca(x,y,t);
            bfs[x][y]=true;
        }
        //
        StringBuilder sb=new StringBuilder();

        ArrayDeque<int[]> q=new ArrayDeque<>();

        bfs[X][Y]=true;
        int answerH=0;
        int answerT=0;
        q.add(new int[]{X,Y,0});


        while(!q.isEmpty()){

            int[] p=q.poll();

            int px=p[0];
            int py=p[1];

            if(answerH<map[px][py]){
                answerH=map[px][py];
                answerT=p[2];
            }


            for(int a=0;a<4;a++){
                int ni=px+di[a];
                int nj=py+dj[a];
                if(ni>0&&ni<=N&&nj>0&&nj<=M&&!bfs[ni][nj]&&time[ni][nj]>p[2]+1){
                    bfs[ni][nj]=true;
                    q.add(new int[]{ni,nj,p[2]+1});
                }

            }
        }

        sb.append(answerH+" "+answerT);

        System.out.println(sb);


    }
    public static void volca(int x,int y, int t){
        ArrayDeque<int[]> q=new ArrayDeque<>();

        if(time[x][y]<t) return;
        time[x][y]=t;

        q.add(new int[]{x,y,t});
        while(!q.isEmpty()){
            int[] p=q.poll();

            int px=p[0];
            int py=p[1];

            time[px][py]=p[2];
            for(int a=0;a<4;a++){
                int ni=px+di[a];
                int nj=py+dj[a];
                if(ni>0&&ni<=N&&nj>0&&nj<=M&&time[ni][nj]>p[2]+1){
                    time[ni][nj]=p[2]+1;
                    q.add(new int[]{ni,nj,p[2]+1});
                }

            }

        }
    }
}