import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int d = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        double ratio = Math.sqrt((double) d * d / (h * h + w * w));
        int height = (int) Math.floor(h * ratio);
        int width = (int) Math.floor(w * ratio);

        System.out.println(height + " " + width);
    }
}
