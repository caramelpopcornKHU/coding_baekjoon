import java.io.*;
import java.util.*;

public class Main {

	static char[][] arr;
	static int n;

	public void star(int x, int y, int n) {

		if (n == 1)
			return;

		// 3분의 1
		int size = n / 3;

		// * * *
		// *여기* <- 여기가 빵꾸 뚫을 곳 1,1인 곳
		// * * *

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (i == 1 && j == 1) {
					// 빵꾸 부분
					for (int p = x + size; p < x + size * 2; p++) {
						for (int q = y + size; q < y + size * 2; q++) {
							arr[p][q] = ' ';
						}
					}

				} else {
					// 처음에 생각했던건 왼쪽 위만 재귀가 도는거고
					// 이제는 window가 이동하면서 3분의 1토막 나서 갈거야
					star(x + i * size, y + j * size, size);
				}
			}
		}

	}

//	public void makeBlank(int x, int y, int size) {
//		for(int i = x; i < x + size; i++) {
//			for(int j = y; j < y + size; j++) {
//				arr[i][j] = ' ';
//			}
//		}
//	}
//	
//	public void star(int x, int y, int n) {
//		if (n == 1)
//			return;
//
//		int size = n / 3;
//
//		for (int i = 0; i < 3; i++) {
//			for (int j = 0; j < 3; j++) {
//				if (i == 1 && j == 1) {
//					makeBlank(x + i * size, y + j * size, size);
//				} else {
//					star(x + i * size, y + j * size, size);
//				}
//			}
//		}
//
//	}

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		n = Integer.parseInt(br.readLine());

		arr = new char[n][n];
		for (int i = 0; i < n; i++) {
			Arrays.fill(arr[i], '*');
		}

		T.star(0, 0, n);

		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				bw.write(arr[i][j]);
			}
			bw.write("\n");
		}
		bw.flush();

	}
}