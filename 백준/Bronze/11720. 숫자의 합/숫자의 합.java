import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		Main T = new Main();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		String s = br.readLine();
		
		int sum = 0;
		for(char x : s.toCharArray()) {
			sum += Integer.parseInt(Character.toString(x));
		}
		System.out.println(sum);
		

	}

}
