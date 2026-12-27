import java.io.*;
import java.util.*;

public class Main {

	static int[] ch;

	public int BFS(int f, int s, int g, int u, int d) {
		int step = 0;

		Deque<Integer> Q = new ArrayDeque<>();
		Q.offer(s);

		// s에서 시작해서 g를 찾는 로직
		while (!Q.isEmpty()) {

			step++;
			Deque<Integer> list = new ArrayDeque<>();

			while (!Q.isEmpty()) {
				list.offer(Q.poll());
			}

			while (!list.isEmpty()) {
				int cur = list.poll();
				if (cur + u == g || cur - d == g) {
					return step;
				}

				if (cur + u <= f && cur + u > 0 && ch[cur + u] == 0) {
					Q.offer(cur + u);
					ch[cur + u] = 1;
				}

				if (cur - d <= f && cur - d > 0 && ch[cur - d] == 0) {
					Q.offer(cur - d);
					ch[cur - d] = 1;
				}
			}

		}
		// 만약 위의 로직으로 찾지 못한다면, 0을 리턴함으로써 찾지 못 함을 시사.
		return 0;
	}

	public static void main(String[] args) throws IOException {
		// 정답 함수 호출용 인스턴스
		Main test = new Main();
		// 인력 부분
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		// F, S, G, U, D
		int f = Integer.parseInt(st.nextToken());
		int s = Integer.parseInt(st.nextToken());
		int g = Integer.parseInt(st.nextToken());
		int u = Integer.parseInt(st.nextToken());
		int d = Integer.parseInt(st.nextToken());

		if(s == g) {
			System.out.println("0");
			return;
		}
		
		// 방문 층수 체크 배열
		ch = new int[f + 1];
		// s는 시작 층수 이니. 이미 방문임으로 check
		ch[s] = 1;

		int answer = test.BFS(f, s, g, u, d);

		if (answer == 0) {
			System.out.println("use the stairs");
		} else {
			System.out.println(answer);
		}

	}

}
