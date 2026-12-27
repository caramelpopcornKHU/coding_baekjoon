import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int t = Integer.parseInt(br.readLine());
		String[] s = new String[t];

		for (int i = 0; i < t; i++) {
			s[i] = br.readLine();
		}

		for (String x : s) {
			System.out.println(x.toCharArray()[0] + "" + x.toCharArray()[x.length() - 1]);
		}

	}

}