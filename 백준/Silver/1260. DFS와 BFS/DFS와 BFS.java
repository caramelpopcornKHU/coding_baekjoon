import java.util.*;
import java.io.*;

public class Main {

	static ArrayList<TreeSet<Integer>> graph;
	static int[] chDFS;
	static int[] chBFS;

	static ArrayList<Integer> answerDFS;
	static ArrayList<Integer> answerBFS;
	
	public void DFS(int N, int V, int dept) {
		// 종료
		
		if(dept == N) {
			return;
		}
		
		for (int x : graph.get(V)) {
			if(chDFS[x] == 0) {
				chDFS[x] = 1;
				answerDFS.add(x);
				DFS(N, x, dept + 1);
			}
		}
		
		
	}

	public void BFS(int N, int startingV) {
		Deque<Integer> queue = new ArrayDeque<>();
		queue.offer(startingV);
		
		while(!queue.isEmpty()) {
			int v = queue.poll();
			
			for (int x : graph.get(v)) {
				if(chBFS[x] == 0) {
					chBFS[x] = 1;
					answerBFS.add(x);
					queue.offer(x);
				}
			}
		}
		
	}

	public static void main(String[] args) throws IOException {
		// test 실행용 인스턴스
		Main test = new Main();

		// 그래프 생성
		graph = new ArrayList<>();

		// 입력 로직
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());
		chDFS = new int[N + 1];
		chBFS = new int[N + 1];

		answerDFS = new ArrayList<>();
		answerBFS = new ArrayList<>();
		
		for (int i = 0; i <= N; i++) {
			graph.add(new TreeSet<Integer>());
		}
		int M = Integer.parseInt(st.nextToken());
		int startingV = Integer.parseInt(st.nextToken());

		
		chDFS[startingV] = 1;
		chBFS[startingV] = 1;
		answerDFS.add(startingV);
		answerBFS.add(startingV);
		
		// from -> to 가능
		// to -> from 가능
		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());

			graph.get(from).add(to);
			graph.get(to).add(from);
		}

		test.DFS(N, startingV, 0);
		test.BFS(N, startingV);
		
		for(int answer : answerDFS) {
			System.out.print(answer + " ");
		}
		
		System.out.println();
		
		for(int answer : answerBFS) {
			System.out.print(answer + " ");
		}

	}

}
