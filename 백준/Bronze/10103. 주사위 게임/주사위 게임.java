import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int chang = 100;
        int sang = 100;
        
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int diceChang = Integer.parseInt(st.nextToken());
            int diceSang = Integer.parseInt(st.nextToken());
            
            if (diceChang > diceSang) {
                sang -= diceChang;
            } else if (diceChang < diceSang) {
                chang -= diceSang;
            }
        }
        
        System.out.println(chang);
        System.out.println(sang);
    }
}
