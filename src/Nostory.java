import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Nostory {
	public static int t, n, k;
	public static ArrayList<Long> a = new ArrayList<>();
	public static ArrayList<Long> b = new ArrayList<>();

	public static void main(String[] args) throws IOException {
		var in = new Scanner(new FileReader("nostory.in"));

		t = in.nextInt();
		in.nextLine();
		n = in.nextInt();

		if (t == 2) {
			k = in.nextInt();
		}

		in.nextLine();

		for (int i = 0; i < n; i++) {
			a.add(in.nextLong());
		}
		in.nextLine();
		for (int i = 0; i < n; i++) {
			b.add(in.nextLong());
		}

		Long sum;
		if (t == 1) {
			sum = solve1();
		} else {
			sum = solve2Greedy();
		}

		try (var out = new PrintStream("nostory.out")) {
			out.println(sum);
		} catch (java.lang.Exception e) {
			System.out.println("Unable to write to file");
		}
	}

	public static Long solve1() {
		// listele se combina si se insumeaza ultimele n cele mai mari numere
		ArrayList<Long> combined = new ArrayList<>();
		Long sum = 0L;
		combined.addAll(a);
		combined.addAll(b);

		combined.sort(Collections.reverseOrder());

		for (int i = 0; i < n; i++) {
			sum += combined.get(i);
		}

		return sum;
	}

	public static Long solve2Greedy() {
		// memoreaza pozitiile fiecarui numar in sirul A sau B
		Map<Long, Integer> posMap = new HashMap<>();
		for (int i = 0; i < n; i++) {
			posMap.put(a.get(i), i);
			posMap.put(b.get(i), i);
		}

		ArrayList<Long> combined = new ArrayList<>();
		Long sum = 0L;
		combined.addAll(a);
		combined.addAll(b);

		combined.sort(Collections.reverseOrder());

		// memoreaza ce pozitii in A sau B au fost deja utilizate
		boolean[] visited = new boolean[n];

		for (int i = 0; i < n; i++) {
			Long current = combined.get(i);
			int position = posMap.get(current);

			if (visited[position]) {
				// ambele nr. mari de pe o pozitie se pot folosi doar printr-o interschimbare
				if (k > 0) {
					k--;
					sum += current;
				} else {
					n++;	// se sare peste acest numar
				}
			} else {
				sum += current;
				visited[position] = true;
			}
		}

		return sum;
	}
}