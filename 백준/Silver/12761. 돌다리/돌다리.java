import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static int[] dp=new int[100001];
    public static int A,B,N,M;
    public static final int MAX=100000;
    public static void main(String[] args) throws IOException {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());

        A=Integer.parseInt(st.nextToken());
        B=Integer.parseInt(st.nextToken());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());

        init();

        ArrayDeque<int[]> q=new ArrayDeque<>();
        q.add(new int[]{N,0});
        dp[N]=0;
        while(!q.isEmpty()){

            int[] p=q.poll();

            //좌 A,B,1
            if(p[0]>=A&&dp[p[0]-A]>dp[p[0]]+1){
                q.add(new int[]{p[0]-A,dp[p[0]]+1});
                dp[p[0]-A]=dp[p[0]]+1;
            }

            if(p[0]>=B&&dp[p[0]-B]>dp[p[0]]+1){
                q.add(new int[]{p[0]-B,dp[p[0]]+1});
                dp[p[0]-B]=dp[p[0]]+1;
            }

            if(p[0]>0&&dp[p[0]-1]>dp[p[0]]+1){
                q.add(new int[]{p[0]-1,dp[p[0]]+1});
                dp[p[0]-1]=dp[p[0]]+1;
            }

            //우 A,B,1
            if(p[0]+A<=MAX&&dp[p[0]+A]>dp[p[0]]+1){
                q.add(new int[]{p[0]+A,dp[p[0]]+1});
                dp[p[0]+A]=dp[p[0]]+1;
            }

            if(p[0]+B<=MAX&&dp[p[0]+B]>dp[p[0]]+1){
                q.add(new int[]{p[0]+B,dp[p[0]]+1});
                dp[p[0]+B]=dp[p[0]]+1;
            }

            if(p[0]+1<=MAX&&dp[p[0]+1]>dp[p[0]]+1){
                q.add(new int[]{p[0]+1,dp[p[0]]+1});
                dp[p[0]+1]=dp[p[0]]+1;
            }

            //우 A배, B배
            if(p[0]*A<=MAX&&dp[p[0]*A]>dp[p[0]]+1){
                q.add(new int[]{p[0]*A,dp[p[0]]+1});
                dp[p[0]*A]=dp[p[0]]+1;
            }
            if(p[0]*B<=MAX&&dp[p[0]*B]>dp[p[0]]+1){
                q.add(new int[]{p[0]*B,dp[p[0]]+1});
                dp[p[0]*B]=dp[p[0]]+1;
            }

            if(dp[M]!=Integer.MAX_VALUE) break;
        }
        System.out.println(dp[M]);
    }
    public static void init(){
        for(int i=0;i<=100000;i++){
            dp[i]=Integer.MAX_VALUE;
        }
    }


}