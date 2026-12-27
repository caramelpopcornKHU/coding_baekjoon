import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		HashMap<Integer, Integer> map = new HashMap<>();

		// -1로 초기화
		for (int i = 97; i <= 122; i++) {
			map.put(i, -1);
		}
		int cnt = 0;
		for (int x : br.readLine().toCharArray()) {
			if (map.get(x) == -1)
				map.put(x, cnt);
			cnt++;

		}
		for(int x : map.keySet()) {
			System.out.print(map.get(x) + " ");
		}

	}

}