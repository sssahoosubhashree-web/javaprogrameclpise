package pattern;
public class pattern6 {
	public static void main(String[] args) {
		for (int r = 1; r <= 5; r++) {
			for (int sp = 5; sp >= r; sp--) {
				System.out.print(" ");
			}
			for (int str = 1; str <= r; str++) {
				System.out.print("* ");

			}
			System.out.println();
		}

	}
}
