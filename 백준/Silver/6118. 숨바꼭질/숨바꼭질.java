import java.io.*;
import java.util.*;


public class Main {

    public static int[] dijk;
    public static int N,M;
    public static ArrayList<Integer>[] edges;
    public static void main(String[] args) throws IOException {

        //1번 노드에서 최장거리의 노드를 찾는 문제
        //최단이 아닌 최장이라
        //아 모든 노드의 최단거리를 구한 상태에서 최장인 것

        // 크루스칼 프림 하나 뭐더라 그게 답인데.
        // 으아아아 다까먹었다
        // 다익스트라 크루스칼 프림
        // 오 플로이드 와샬이다
        // 근데 n3인데 . n이 2만이면 아닌 것 같기도
        // 조건 종료 없는 다익스트라?
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());

        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());

        edges=new ArrayList[N+1];
        dijk=new int[N+1];

        for(int i=1;i<=N;i++) {
            edges[i]=new ArrayList<>();
            dijk[i]=Integer.MAX_VALUE;
        }

        for(int i=0;i<M;i++){
            st=new StringTokenizer(br.readLine());
            int s=Integer.parseInt(st.nextToken());
            int e=Integer.parseInt(st.nextToken());

            edges[s].add(e);
            edges[e].add(s);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return Integer.compare(o1[1],o2[1]);
            }
        });

        pq.add(new int[]{1,0});
        dijk[1]=0;

        while(!pq.isEmpty()){
            int[] p=pq.poll();

            //if(dijk[p[0]]<p[1]) continue;;

            for(int next:edges[p[0]]){
                if(dijk[next]>p[1]+1){
                    dijk[next]=p[1]+1;
                    pq.add(new int[]{next,dijk[next]});
                }
            }
        }

        int max=0;
        int node=-1;
        int cnt=0;

        for(int i=1;i<=N;i++){
            if(max<dijk[i]){
                max=dijk[i];
                node=i;
                cnt=1;
            }else if(max==dijk[i]){
                cnt++;
            }
        }
        StringBuilder sb=new StringBuilder();
        sb.append(node+" "+max+" "+cnt);
        System.out.println(sb);

    }

}