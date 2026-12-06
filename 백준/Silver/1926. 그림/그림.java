import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static int n, m;
    private static int[][] arr;
    static int size = 0;
    static int max = 0;

    private static final int[] dx = {0, 0, -1, 1};
    private static final int[] dy = {-1, 1, 0, 0};

    private static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }

    private static int findCount() {
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 1) {
                    dfs(i, j);
                    cnt++;
                }

                if (size > max) {
                    max = size;
                }

                size = 0;
            }
        }

        return cnt;
    }

    private static void dfs(int x, int y) {
        size++;
        arr[x][y] = 0;

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= n || nx < 0 || ny >= m || ny < 0) {
                continue;
            }

            if (arr[nx][ny] == 1) {
                dfs(nx, ny);
            }
        }
    }

    private static void run() throws IOException {
        input();
        int cnt = findCount();

        System.out.println(cnt);
        System.out.println(max);
    }

    public static void main(String[] args) throws IOException {
        run();
    }
}
