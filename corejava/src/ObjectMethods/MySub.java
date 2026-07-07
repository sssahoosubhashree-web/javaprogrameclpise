package ObjectMethods;
import java.util.Scanner;

public class MySub {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = "ROOMAN";
		String t = "";
		System.out.println("Starting Index :");
		int s1 = scan.nextInt();
		System.out.println("Ending Index:");
		int s2 = scan.nextInt();
		for (int i = s1; i <= s2; i++) {
			t = t + s.charAt(i);
		}

		System.out.println(t);

	}

}

