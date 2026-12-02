import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int t, m, n, k;
    static int[][] arr;

    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0, 0};

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void testCaseInput() throws IOException {
        t = Integer.parseInt(br.readLine());
    }

    public static void input() throws IOException {
        StringTokenizer st;
        
        st = new StringTokenizer(br.readLine());

        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        arr = new int[n][m];

        for (int j = 0; j < k; j++) {
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            arr[y][x] = 1;
        }
    }

    public static void dfs(int y, int x) {
        arr[y][x] = 0;

        for (int i = 0; i < 4; i++) {
            int ny = y + dy[i];
            int nx = x + dx[i];

            if (ny >= n || nx >= m || ny < 0 || nx < 0) {
                continue;
            }

            if (arr[ny][nx] == 1) {
                dfs(ny, nx);
            }
        }
    }

    public static void run() throws IOException {
        testCaseInput();

        for (int i = 0; i < t; i++) {
            input();

            int cnt = 0;

            for (int j = 0; j < n; j++) {
                for (int k = 0; k < m; k++) {
                    if (arr[j][k] == 1) {
                        dfs(j, k);
                        cnt++;
                    }
                }
            }

            System.out.println(cnt);
        }
    }

    public static void main(String[] args) throws IOException {
        run();
    }
}
