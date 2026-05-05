import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import static java.lang.Math.pow;
import java.util.ArrayList;

public class Badgpt {
	public static long ZERO = 48;	// cifra 0 la in.read() are asociat numarul 48
	public static int N_TO_INT = (int) 'n';	// numarul asociat literei n
	public static int U_TO_INT = (int) 'u';	// numarul asociat literei n
	public static long MOD = (long) (pow(10, 9) + 7);

	public static long[] baseMatrix = new long[4];	// matricea [1 1; 1 0]
	// dpFiboMatrix[i] = matricea de baza ridicata la puterea 2^i
	public static long[][] dpFiboMatrix = new long[65][4];
	public static int matrixCnt;	// indexul ultimei matrici introduse in dpFiboMatrix

	public static void main(String[] args) throws IOException {
		// initializare matrici pentru calcul numerelor Fibonacci
		for (int i = 0; i < 3; i++) {
			baseMatrix[i] = 1;
		}
		baseMatrix[3] = 0;
		dpFiboMatrix[0] = baseMatrix;
		matrixCnt = 0;

		var in = new FileReader("badgpt.in");
		long rez = posibilitiesDp(in);
		try (var out = new PrintStream("badgpt.out")) {
			out.println(rez);
		} catch (java.lang.Exception e) {
			System.out.println("Unable to write to file");
		}
	}

	public static long posibilitiesDp(FileReader in) throws IOException {
		// dp[i] = nr. de posibilitati cu primele i grupuri comprimate de 'n' sa 'u'
		ArrayList<Long> dp = new ArrayList<Long>();
		dp.add(1L);		// incepe de la o posibilitate

		int letter = in.read();
		int digit;
		long number;
		while (true) {
			number = 0;
			if (letter == -1) {		// EOF
				break;
			}

			if (letter == N_TO_INT || letter == U_TO_INT) {
				digit = in.read();
				while (digit >= ZERO && digit <= ZERO + 9) {
					// este citit numarul de aparitii cifra cu cifra
					number = number * 10 + (digit - ZERO);
					digit = in.read();
				}
				dp.add((dp.get(dp.size() - 1) * computeFibo(number)) % MOD);
			} else {
				digit = in.read();
				while (digit >= ZERO && digit <= ZERO + 9) {
					digit = in.read();
				}
			}
			if (digit == -1) {	// EOF
				break;
			}
			letter = digit;	// urmatoarea litera
		}

		return dp.get(dp.size() - 1);
	}

	public static int[] toBinary(long n) {
		int[] b = new int[65];
		for (int i = 0; n > 0; i++) {
			b[i] = (int) (n & 1);
			n >>= 1;
		}
		return b;
	}

	// umple vectorul de matrici pana la pozitia len
	public static void fillFiboMatrixArray(int len) {
		if (matrixCnt >= len) {
			return;
		}
		for (int i = matrixCnt + 1; i <= len; i++) {
			dpFiboMatrix[i] = multiply2x2(dpFiboMatrix[i - 1], dpFiboMatrix[i - 1]);
		}
		matrixCnt = len;
	}

	// inmulteste 2 matrici de dimensiuni 2x2
	public static long[] multiply2x2(long[]m1, long[]m2) {
		if (m1.length != 4 || m2.length != 4) {
			return null;
		}
		long[] rez = new long[4];
		rez[0] = ((m1[0] * m2[0]) % MOD + (m1[1] * m2[2]) % MOD) % MOD;
		rez[1] = ((m1[0] * m2[1]) % MOD + (m1[1] * m2[3]) % MOD) % MOD;
		rez[2] = ((m1[2] * m2[0]) % MOD + (m1[3] * m2[2]) % MOD) % MOD;
		rez[3] = ((m1[2] * m2[1]) % MOD + (m1[3] * m2[3]) % MOD) % MOD;
		return rez;
	}

	// calculeaza numarul Fibonacci de la pozitia cu reprezentarea binary data
	public static long computeFibo(long n) {
		long[] matrix;
		int[] binary;
		binary = toBinary(n);
		matrix = new long[] {1, 0, 0, 1};
		for (int i = 0; i < binary.length; i++) {
			if (binary[i] == 1) {
				fillFiboMatrixArray(i);
				matrix = multiply2x2(dpFiboMatrix[i], matrix);
			}
		}
		// inmultirea matricii cu vectorul [1; 0] (numerele fibonacci F1 si F0);
		return matrix[0];
	}
}
