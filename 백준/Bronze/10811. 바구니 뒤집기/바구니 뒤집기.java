import java.io.*;
import java.util.*;

public class Main {

	public void solution(int n, int m, int[][] changer) {
		int[] arr = new int[n + 1];

		// 초기화
		for (int i = 1; i <= n; i++)
			arr[i] = i;

		for (int i = 0; i < m; i++) {

			int lt = changer[i][0];
			int rt = changer[i][1];

			while (lt < rt) {
				int temp = arr[lt];
				arr[lt] = arr[rt];
				arr[rt] = temp;
				lt++;
				rt--;
			}

		}

		// 출력 로직
		for (int i = 1; i <= n; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int[][] changer = new int[m][2];

		for (int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < 2; j++) {
				changer[i][j] = Integer.parseInt(st.nextToken());
			}
		}

		T.solution(n, m, changer);

	}
}