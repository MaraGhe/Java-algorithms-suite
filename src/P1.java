import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

public class P1 {
	static int N, M;
	static ArrayList<Distance> distances;
	static ArrayList<Edge> edges;

	public static void main(String[] args) throws IOException {
		PrintStream printer = new PrintStream("p1.out");
		try {
			Scanner reader = new Scanner(new FileReader("p1.in"));
			N = Integer.parseInt(reader.nextLine());
			distances = new ArrayList<>(N);

			// cerinta mentioneaza ca primul nod e mereu radacina
			if (reader.nextInt() != 0) {
				printer.println(-1);
				return;
			}

			for (int i = 2; i <= N; i++) {
				int d = reader.nextInt();
				if (d == 0) {	// nu pot fi doua radacini
					printer.println(-1);
					return;
				}
				distances.add(new Distance(i, d));
			}
		} catch (Exception e) {
			System.out.println("Failed to open p1.in file");
		}

		M = fillEdges();
		printer.println(M);
		if (M != -1) {
			for (int i = 0; i < M; i++) {
				printer.println(edges.get(i).toString());
			}
		}
	}

	/**
	 * formeaza lista de muchii
	 * @return numarul de muchii sau -1 daca vectorul de distante e invalid
	 */
	private static int fillEdges() {
		// nodurile sortate in functie de distanta fata de radacina
		distances.sort(Distance::compareTo);
		edges = new ArrayList<>(N);

		int lastNode = 1;
		Distance lastDistance = new Distance(1, 0);
		for (Distance d : distances) {
			// diferenta intre 2 distante din vector poate fi cel mult 1
			if (d.compareTo(lastDistance) > 1) {
				return -1;
			}

			// distanta s-a schimbat cu 1 => arborele coboara cu un nivel
			if (d.compareTo(lastDistance) == 1) {
				lastDistance = new Distance(lastNode, d.distance);
				edges.add(new Edge(lastNode, d.node));
			} else {
				edges.add(new Edge(lastDistance.node, d.node));
			}

			lastNode = d.node;
		}
		System.out.println(distances);
		System.out.println(edges);

		// singurul numar posibil de muchii in arborele construit
		return N - 1;
	}
}

// distanta dintre nodul radacina al grafului si alt nod
class Distance implements Comparable<Distance> {
	int node, distance;

	public Distance(int node, int distance) {
		this.node = node;
		this.distance = distance;
	}

	public int compareTo(Distance o) {
		return distance - o.distance;
	}

	@Override
	public String toString() {
		return node + " " + distance;
	}
}

// muchia from -> to
class Edge {
	int from, to;

	public Edge(int from, int to) {
		this.from = from;
		this.to = to;
	}

	@Override
	public String toString() {
		return from + " " + to;
	}
}