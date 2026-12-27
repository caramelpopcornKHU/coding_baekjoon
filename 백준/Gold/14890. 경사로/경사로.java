import java.io.*;
import java.util.*;

public class Main {

	static int N, L;
	static int[][] mapRow, mapCol;

	public boolean checkPath(int[] line) {
		boolean[] isSlopeIn = new boolean[N];

		for (int i = 0; i < N - 1; i++) {

			int diff = line[i] - line[i + 1];

			if (diff == 0)
				continue;

			// 내려가기 경우
			else if (diff == 1) {

				for (int k = 1; k <= L; k++) {
					if (i + k >= N)
						return false;

					// 평탄해야한다.
					if (line[i + 1] != line[i + k]) {
						return false;
					}

					// 이미 슬로프가 있다면
					if (isSlopeIn[i + k] == true)
						return false;

					// 슬로프 설치
					isSlopeIn[i + k] = true;
				}

			}
			// 올라가기
			else if (diff == -1) {

				for (int k = 0; k < L; k++) {
					if (i - k < 0)
						return false;

					// 평탄해야한다.
					if (line[i] != line[i - k]) {
						return false;
					}

					// 이미 슬로프가 있다면
					if (isSlopeIn[i - k] == true)
						return false;

					// 슬로프 설치
					isSlopeIn[i - k] = true;
				}

			}

			// 차이가 2칸이상이면 그 줄은 못쓰는 줄
			else {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		L = Integer.parseInt(st.nextToken());

		mapRow = new int[N][N];
		mapCol = new int[N][N];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < N; j++) {
				int num = Integer.parseInt(st.nextToken());
				mapRow[i][j] = num;
				mapCol[j][i] = num;
			}
		}

		int answer = 0;
		for (int i = 0; i < N; i++) {
			if (T.checkPath(mapRow[i]))
				answer++;
			if (T.checkPath(mapCol[i]))
				answer++;
		}

		System.out.println(answer);

	}
}
