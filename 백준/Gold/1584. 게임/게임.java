import java.util.*;
import java.io.*;

public class Main {

    public static int[] di=new int[] {1,0,-1,0};
    public static int[] dj=new int[] {0,1,0,-1};
    public static boolean[][] d=new boolean[501][501];
    public static boolean[][] death=new boolean[501][501];

    public static List<int[]> danger=new ArrayList<>();
    public static List<int[]> dath=new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();
        StringTokenizer st;

        for (boolean[] row : d) {
            Arrays.fill(row, true);
        }

        //위험구역 수
        int N=Integer.parseInt(br.readLine());
        for(int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());

            int x1=Integer.parseInt(st.nextToken());
            int y1=Integer.parseInt(st.nextToken());
            int x2=Integer.parseInt(st.nextToken());
            int y2=Integer.parseInt(st.nextToken());

            initD(x1,y1,x2,y2);

            danger.add(new int[]{x1,y1,x2,y2});

        }

        //죽음 구역 수
        int M=Integer.parseInt(br.readLine());
        for(int i=0;i<M;i++){
            st=new StringTokenizer(br.readLine());

            int x1=Integer.parseInt(st.nextToken());
            int y1=Integer.parseInt(st.nextToken());
            int x2=Integer.parseInt(st.nextToken());
            int y2=Integer.parseInt(st.nextToken());

            dath.add(new int[] {x1,y1,x2,y2});

            int minX=Math.min(x1,x2);
            int maxX=Math.max(x1,x2);
            int minY=Math.min(y1,y2);
            int maxY=Math.max(y1,y2);

            for(int x=minX;x<=maxX;x++){
                for(int y=minY;y<=maxY;y++){
                    death[x][y]=true;
                }
            }
        }

        // 접근 불가 지역 있음
        // 위험 구역은 이동에 생명 1 코스트
        // 안전 구역은 ㄱㅊ
        // 0,0 에서 500,500 이동
        // 상하좌우 이동


        PriorityQueue<int[]> pq = new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return Integer.compare(o1[2], o2[2]);
            }
        });


        int[][] dijk=new int[501][501];

        for (int[] row : dijk) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dijk[0][0]=0;
        pq.add(new int[] {0,0,0});

        while (!pq.isEmpty()) {
            int[] p = pq.poll();

            // 이미 더 짧은 경로로 갱신된 경우 무시
            if (p[2] > dijk[p[0]][p[1]]) continue;

            for (int a = 0; a < 4; a++) {
                int ni = p[0] + di[a];
                int nj = p[1] + dj[a];
                int cost = p[2];

                if (ni >= 0 && ni <= 500 && nj >= 0 && nj <= 500
                        && dathArea(ni, nj)) {

                    // 코스트 증가 여부 확인
                    if (!d[ni][nj]) {
                        cost++;
                    }

                    // 기존 최단 거리보다 작으면 갱신
                    if (dijk[ni][nj] > cost) {
                        dijk[ni][nj] = cost;
                        pq.add(new int[]{ni, nj, cost});
                    }
                }
            }
        }

        // 도착할 수 없는 경우 -1
        System.out.println(
            dijk[500][500] == Integer.MAX_VALUE ? -1 : dijk[500][500]
        );

    }


    //들어갈 수 있는 곳인지 판별
    public static boolean dathArea(int ni, int nj) {

        //ni,nj가 위험구역 내에 들어가는지 확인
        return !death[ni][nj];
    }

    //코스트가 증가하는지 판별
//    public static boolean needCost(int pi, int pj,int ni, int nj) {
//
//        if(d[pi][pj]) {// 안전 구역에서 위험구역으로 가면
//            if(!d[ni][nj]) return true;
//        }
//
//        return false;
//
//    }


    //false가 위험구역
    public static void initD(int x1,int y1,int x2,int y2){
        if(x1>x2){
            int sub=x1;
            x1=x2;
            x2=sub;
        }

        if(y1>y2){
            int sub=y1;
            y1=y2;
            y2=sub;
        }
        for(int i=x1;i<=x2;i++){
            for(int j=y1;j<=y2;j++) {
                d[i][j]=false;
            }
        }
    }
}