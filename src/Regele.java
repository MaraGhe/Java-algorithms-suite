import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Regele {
	public static int n, q;
	public static ArrayList<Integer> cities, distancesEven, distancesOdd, costPerCities;

	public static void main(String[] args) throws IOException {
		var in = new Scanner(new FileReader("regele.in"));

		n = in.nextInt();
		in.nextLine();
		cities = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			cities.add(in.nextInt());
		}
		in.nextLine();

		distancesEven = new ArrayList<>();	// distantele pt. orasele pe pozitie para
		distancesOdd = new ArrayList<>();	// distantele pt. orasele pe pozitie impara
		distancesOdd.add(cities.get(1) - cities.get(0));
		int order = 1;
		for (int i = 1; i < n - 1; i++) {
			if (order == 1) {
				distancesEven.add((cities.get(i + 1) - cities.get(i - 1)));
			} else {
				distancesOdd.add((cities.get(i + 1) - cities.get(i - 1)));
			}
			order *= -1;
		}
		distancesOdd.add(cities.get(n - 1) - cities.get(n - 2));

		Collections.sort(distancesEven);
		Collections.sort(distancesOdd);

		// costPerCities[i] = nr. minim de negustori pentru a activa oricare i orase
		costPerCities = new ArrayList<>(n);
		fillCostsArray();

		q = in.nextInt();
		in.nextLine();
		try (var out = new PrintStream("regele.out")) {
			for (int i = 0; i < q; i++) {
				int merchants = in.nextInt();
				out.println(findPositionDivEtImp(merchants));
			}
		} catch (java.lang.Exception e) {
			System.out.println("Unable to write to file");
		}
	}

	// calculeaza costPerCities pentru fiecare numar de orase
	public static void fillCostsArray() {
		costPerCities.add(0);
		int maxArrayLen = Math.max(distancesEven.size(), distancesOdd.size());
		for (int i = 1; i < maxArrayLen; i++) {
			costPerCities.add(Math.max(sumLast(i, distancesEven), sumLast(i, distancesOdd)));
		}
	}

	// gaseste suma ultimelor x elemente din sirul array
	public static int sumLast(int x, ArrayList<Integer> array) {
		int sum = 0;
		for (int i = array.size() - x; i >= 0 && i < array.size(); i++) {
			sum += array.get(i);
		}
		return sum;
	}

	// gaseste numarul maxim de orase ce pot fi activate cu un numar de negustori
	public static int findPositionDivEtImp(int merchants) {
		if (merchants >= costPerCities.get(costPerCities.size() - 1)) {
			return n;
		}

		int start = 0, end = costPerCities.size() - 1, mid, rez = 0;
		while (start < end) {
			mid = (start + end) / 2;
			if (merchants >= costPerCities.get(mid)) {
				rez = mid;
				start = mid + 1;
			} else {
				end = mid;
			}
		}
		return rez;
	}
}
