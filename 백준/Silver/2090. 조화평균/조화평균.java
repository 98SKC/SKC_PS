import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int N=Integer.parseInt(br.readLine());

        StringTokenizer st=new StringTokenizer(br.readLine());

        long[] arr=new long[N];
        for(int i=0;i<N;i++){
            arr[i]=Long.parseLong(st.nextToken());
        }

        long lcm=arr[0];
        for(int i=1;i<N;i++){
            lcm=LCM(lcm,arr[i]);
        }

        long child=0;
        long parent=lcm;

        for(int i=0;i<N;i++){
            child+=lcm/arr[i];
        }

        long mod=GCD(child,parent);

        child/=mod;
        parent/=mod;

        System.out.println(parent+"/"+child);
    }

    public static long GCD(long a, long b){
        if(b==0) return a;
        return GCD(b,a%b);
    }

    public static long LCM(long a, long b){
        return a/GCD(a,b)*b;
    }
}