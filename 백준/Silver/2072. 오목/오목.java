import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static int[][] map=new int[20][20];
    public static int[] di=new int[]{0,0,1,-1 ,-1,1,-1,1};//좌 우 상 하 좌상우하, 좌하우상
    public static int[] dj=new int[]{-1,1,0,0 ,1,-1,-1,1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int N=Integer.parseInt(br.readLine());
        int answer=-1;
        for(int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());
            int pi=Integer.parseInt(st.nextToken());
            int pj=Integer.parseInt(st.nextToken());
            if(i%2==0){//짝수번이면 흑돌 - 1
                map[pi][pj]=1;
            }else{//홀수번이면 백돌 - 2
                map[pi][pj]=2;
            }

            if(bfs(pi,pj)) {
                answer=i+1;
                break;
            }

        }

        System.out.println(answer);
      
    }

    public static boolean bfs(int pi,int pj){
        boolean[][] v=new boolean[20][20];
        int color=map[pi][pj];
        int cnt=-1; //중복제거위해 -1
        //해당 기준 좌우 5개
        int ni=pi;
        int nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[0];
            nj+=dj[0];
        }

        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[1];
            nj+=dj[1];
        }
        if(cnt==5) return true;


        cnt=-1; //중복제거위해 -1
        //해당 기준 상하 5개
        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[2];
            nj+=dj[2];
        }

        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[3];
            nj+=dj[3];
        }
        if(cnt==5) return true;


        cnt=-1; //중복제거위해 -1
        //해당 기준 / 5개
        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[4];
            nj+=dj[4];
        }

        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[5];
            nj+=dj[5];
        }


        if(cnt==5) return true;
        cnt=-1; //중복제거위해 -1
        //해당 기준 \ 5개
        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[6];
            nj+=dj[6];
        }

        ni=pi;
        nj=pj;

        while(ni>0&&ni<20&&nj>0&&nj<20&&map[ni][nj]==color){
            cnt++;
            ni+=di[7];
            nj+=dj[7];
        }
        if(cnt==5) return true;

        return false;

    }
}