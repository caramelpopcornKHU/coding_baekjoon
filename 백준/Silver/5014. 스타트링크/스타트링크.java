import java.io.*;
import java.util.*;

public class Main {

	// F, S, G, U, D
	public int BFS(int f, int s, int g, int u, int d) {

		int[] dist = new int[f + 1];
		Arrays.fill(dist, -1);
		dist[s] = 0;

		Deque<Integer> Q = new ArrayDeque<>();
		Q.offer(s);

		while (!Q.isEmpty()) {
			int cur = Q.poll();

			if (cur == g) {
				return dist[cur];
			}

			// u
			// 조건 1,2,3 -> 1,2는 범위 안에서 필터 먼저 걸고, 방문X 만 들어갈 수 있음. 조건 순서 중요.
			if (cur + u <= f && cur + u > 0 && dist[cur + u] == -1) {
				dist[cur + u] = dist[cur] + 1;
				Q.offer(cur + u);
			}

			// d
			// 조건 1,2,3 -> 1,2는 범위 안에서 필터 먼저 걸고, 방문X 만 들어갈 수 있음. 조건 순서 중요.
			if (cur - d <= f && cur - d > 0 && dist[cur - d] == -1) {
				dist[cur - d] = dist[cur] + 1;
				Q.offer(cur - d);
			}

		}

		return -1;
	}

	public static void main(String[] args) throws IOException {
		// 정답 method 호출용 인스턴스
		Main test = new Main();

		// 입력 로직
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		// F, S, G, U, D
		int f = Integer.parseInt(st.nextToken());
		int s = Integer.parseInt(st.nextToken());
		int g = Integer.parseInt(st.nextToken());
		int u = Integer.parseInt(st.nextToken());
		int d = Integer.parseInt(st.nextToken());

		int answer = test.BFS(f, s, g, u, d);

		// u,d 버튼으로 도달 못하는 층
		if (answer == -1) {
			System.out.println("use the stairs");
		} else {
			System.out.println(answer);
		}

	}

}
