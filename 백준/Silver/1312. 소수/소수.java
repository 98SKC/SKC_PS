import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        long remainder = a % b;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            remainder *= 10;
            answer = (int) (remainder / b);
            remainder %= b;
        }

        System.out.println(answer);
    }
}
