import java.io.*;
import java.util.*;

public class Main {

	public int solution(int n, int[] arr) {
		int answer = 0;
		
		int cnt = 0;
		
		for(int i = 0; i < n; i++) {
			if(arr[i] == 1) {
				cnt += 1;
				answer += cnt;
			} else {
				
				cnt = 0;
			}
		}
		
		
		return answer;
	}

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int[] arr = new int[n];
		
		st = new StringTokenizer(br.readLine());
		for(int i=0;i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		System.out.println(T.solution(n, arr));

	}
}