package Programs;

class Mychar {
	public static void mycharprint() {
		String t = "";
		for (int i = 65; i <= 75; i++) {
			t = t + (char)i;
			System.out.println(t);
			
		}
		System.out.println(t);
	}
}

public class MyPublic {
	public static void main(String[] args) {
		Mychar.mycharprint();

	}

}
