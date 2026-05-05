import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

public class Walsh {
	public static int n, k;

	public static void main(String[] args) throws IOException {
		var in = new Scanner(new FileReader("walsh.in"));

		n = in.nextInt();
		k = in.nextInt();
		in.nextLine();

		try (var out = new PrintStream("walsh.out")) {
			int x, y;
			for (int i = 0; i < k; i++) {
				x = in.nextInt();
				y = in.nextInt();
				in.nextLine();
				out.println(divEtImpFind(x - 1, y - 1, 0, 0, n, 1));
			}
		} catch (java.lang.Exception e) {
			System.out.println("Unable to write to file");
		}
	}

	// gaseste recursiv numarul de la pozitia x, y
	public static int divEtImpFind(int x, int y, int startX, int startY, int len, int format) {
		// caz de baza 1: matrice cu 1 element
		if (len < 2) {
			return 0;
		}

		// caz de baza 2: matrice cu 2x2 elemente
		if (len == 2) {
			int val1, val2;
			if (format == 1) {	// primele 3 cadrane
				val1 = 0;
				val2 = 1;
			} else {	// al patrulea cadran
				val1 = 1;
				val2 = 0;
			}
			if (x == startX + 1 && y == startY + 1) {
				return val2;
			}
			return val1;
		}

		// pasul recursiv
		int new_len = len / 2;
		if (x < startX + new_len && y < startY + new_len) {    // cadran 1
			return divEtImpFind(x, y, startX, startY, new_len, format);
		} else if (x < startX + new_len && y >= startY + new_len) {    // cadran 2
			return divEtImpFind(x, y, startX, startY + new_len, new_len, format);
		} else if (x >= startX + new_len && y < startY + new_len) {    // cadran 3
			return divEtImpFind(x, y, startX + new_len, startY, new_len, format);
		} else {	// cadran 4
			return divEtImpFind(x, y, startX + new_len, startY + new_len, new_len, format * -1);
		}
	}

}
