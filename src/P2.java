import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class P2 {
	static int N, M, K;
	static int[][] matrix;
	static int[] dx = {-1, 0, 1, 0};
	static int[] dy = {0, 1, 0, -1};

	public static void main(String[] args) throws IOException {
		try {
			Scanner reader = new Scanner(new FileReader("p2.in"));
			N = reader.nextInt();
			M = reader.nextInt();
			K = reader.nextInt();

			matrix = new int[N][M];
			for (int i = 0; i < N; i++) {
				for (int j = 0; j < M; j++) {
					matrix[i][j] = reader.nextInt();
				}
			}
		} catch (Exception e) {
			System.out.println("Unable to read from p2.in file");
		}

		int maxArea = 0;

		// face BFS incepand de la  fiecare element al matricii
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				int area = bfs(i, j);
				maxArea = Math.max(maxArea, area);
			}
		}
		try {
			PrintStream printer = new PrintStream("p2.out");
			printer.println(maxArea);
		} catch (Exception e) {
			System.out.println("Unable to write to p2.out file");
		}
	}

	/** face BFS incepand de la coordonatele date
	 * vectorul int[] reprezinta coordonatele X si Y ale unui element in matrice
	 * @return aria zonei gasite
	 */
	static int bfs(int startX, int startY) {
		Queue<int[]> queue = new LinkedList<>();
		int area = 0;
		queue.add(new int[]{startX, startY});

		boolean[][] visited = new boolean[N][M];
		visited[startX][startY] = true;

		int minVal = matrix[startX][startY];
		int maxVal = matrix[startX][startY];

		while (!queue.isEmpty()) {
			int[] cell = queue.poll();
			area++;
			int x = cell[0], y = cell[1];

			for (int d = 0; d < 4; d++) {
				int nx = x + dx[d];
				int ny = y + dy[d];

				if (nx >= 0 && nx < N && ny >= 0 && ny < M && !visited[nx][ny]) {
					int val = matrix[nx][ny];
					int newMin = Math.min(minVal, val);
					int newMax = Math.max(maxVal, val);

					if (newMax - newMin <= K) {
						visited[nx][ny] = true;
						queue.add(new int[]{nx, ny});
						minVal = newMin;
						maxVal = newMax;
					}
				}
			}
		}
		return area;
	}
}
