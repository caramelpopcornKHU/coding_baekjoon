import java.io.*;
import java.util.*;

public class Main {

	static int N, M;
	static int[][] map, minusMap, ch;
	static int[] dx = { 0, 1, 0, -1 };
	static int[] dy = { 1, 0, -1, 0 };

	public void DFS(int x, int y, int count) {
		for (int k = 0; k < 4; k++) {
			int nx = dx[k] + x;
			int ny = dy[k] + y;

			if (nx > -1 && nx < N && ny > -1 && ny < M && map[nx][ny] != 0 && ch[nx][ny] == 0) {
				ch[nx][ny] = count;
				DFS(nx, ny, count);
			}

		}
	}

	public void addMinusMap(int x, int y) {
		for (int k = 0; k < 4; k++) {
			int nx = dx[k] + x;
			int ny = dy[k] + y;

			if (nx > -1 && nx < N && ny > -1 && ny < M && map[nx][ny] == 0) {
				minusMap[x][y] += 1;
			}

		}
	}

	// 빙산이 1개 false, 빙산이 여러개면 true
	public boolean searchFewBing() {

		// 순회하며 처음부터 2개 이상 빙산이 있는지 탐색.
		// 처음부터 끝까지 순회. 빙산 만나면 체크 + 체크 전염. 만약 다음꺼에서 체크 안된 빙산 만나면 끝.
		int bingCount = 0;

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {

				// 빙산 발견
				if (map[i][j] != 0) {

					// 체크 안된 빙산
					if (ch[i][j] == 0) {

						bingCount++;
						if (bingCount > 1) {
							return true;
						}
						// 체크하기
						ch[i][j] = bingCount;

						// 동기 빙산 순회
						DFS(i, j, bingCount);
					}

					addMinusMap(i, j);

				}

			}
		}

		return false;
	}

	public void melt() {
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				map[i][j] -= minusMap[i][j];
				if (map[i][j] < 0)
					map[i][j] = 0;
			}
		}
	}

	public int dayCount() {
		int day = 0;

		boolean flag = true;
		while (flag) {
			if (searchFewBing()) {
				return day;
			} else {
				// 다음 이터레이션을 위해 0으로 초기화
				for (int i = 0; i < N; i++) {
					Arrays.fill(ch[i], 0);
				}
				// 녹이기
				melt();
				for (int i = 0; i < N; i++) {
					Arrays.fill(minusMap[i], 0);
				}

				day++;
			}
			int zeroFlag = 0;
			for (int i = 0; i < N; i++) {
				for (int j = 0; j < M; j++) {
					zeroFlag += map[i][j];
				}
			}
			if (zeroFlag == 0)
				return 0;

		}

		return day;
	}

	public static void main(String[] args) throws IOException {
		Main test = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		// N M
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		map = new int[N][M];
		minusMap = new int[N][M];
		ch = new int[N][M];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < M; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}

		System.out.println(test.dayCount());

	}
}
