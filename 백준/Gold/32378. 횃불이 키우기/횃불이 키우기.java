import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static int N,K,S;
    public static long[] dp;
    public static int[] arr;
    public static long max=100000000000L;

    public static void main(String[] args) throws IOException {
        //정수 크기를 갖는 오브젝트. 크기가 0이하가 되면 종료. i일차 먹이 섭취시 Ai만큼 크기 증가
        //먹이를 주냐, 2배로 키우냐 선택완료
        // 후자는 k번 가능
        // 크기가 10^11 초과시 MEGA 출력

        //N일 지났을 때 가장 큰 크기를 출력

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());

        N=Integer.parseInt(st.nextToken());
        K=Integer.parseInt(st.nextToken());
        S=Integer.parseInt(st.nextToken());

        if(K>=37){
            System.out.println("MEGA");
            return;
        }

        dp=new long[K+1];
        arr=new int[N+1];

        for(int i=0;i<=K;i++){
            dp[i]=S;
        }

        st=new StringTokenizer(br.readLine());
        for(int i=1;i<=N;i++){
            arr[i]=Integer.parseInt(st.nextToken());
        }

        for(int i=1;i<=N;i++){
            for(int j=K;j>=0;j--){
                long eat=0;
                long upgrade=0;

                if(dp[j]>0){
                    eat=dp[j]+arr[i];
                }

                if(j>0 && dp[j-1]>0){
                    upgrade=dp[j-1]*2;
                }

                dp[j]=Math.max(eat,upgrade);
            }
        }

        long answer=dp[K];
        StringBuilder sb=new StringBuilder();

        if(answer==0){
            sb.append("-1");
        }else if(answer>max){
            sb.append("MEGA");
        }else{
            sb.append(answer);
        }

        System.out.println(sb);
    }
}