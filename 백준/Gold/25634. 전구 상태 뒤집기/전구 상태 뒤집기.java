import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static int[] presum;
    public static int[] reverse;
    public static int[] bright;
    public static int[] diff;
    public static int N;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());

        bright = new int[N + 1];
        presum = new int[N + 1];
        reverse = new int[N + 1];
        diff = new int[N + 1];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= N; i++) {
            bright[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= N; i++) {
            int b = Integer.parseInt(st.nextToken());

            if (b == 1) {
                presum[i] = bright[i];
            } else {
                reverse[i] = bright[i];
            }
        }


        for (int i = 1; i <= N; i++) {
            presum[i] += presum[i - 1];
            reverse[i] += reverse[i - 1];
        }


        for (int i = 1; i <= N; i++) {
            diff[i] = reverse[i] - presum[i];
        }

        int max = Integer.MIN_VALUE;
        int min = diff[0];

        for (int right = 1; right <= N; right++) {

           
            max = Math.max(max, diff[right] - min);

            
            min = Math.min(min, diff[right]);
        }

       
        System.out.println(presum[N] + max);
    }
}