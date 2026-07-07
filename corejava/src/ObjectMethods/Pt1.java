package ObjectMethods;
public class Pt1 {

	public static void main(String[] args) {
		 String s = "ROOMAn";
		//String s = "ROO$MAn";
		String t = "";
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= 65 && s.charAt(i) <= 90) {
				t = t +  (char)(s.charAt(i) + 32);
				//System.out.println(t);
			} else {
				t = t + s.charAt(i);
				System.out.println(t);
			}
		}
		System.out.println("final output "+t);
		
//		String s = "rooma$n";
//		String t = "";
//		for (int i = 0; i < s.length(); i++) {
//			if (s.charAt(i) >= 65 && s.charAt(i) <= 120) {
//				t = t + (char) (s.charAt(i) - 32);
//				System.out.println(t);
//			} else {
//				t = t + s.charAt(i);
//				System.out.println(t);
//			}
//
//		}
//		System.out.println("final output "+t);
	}

}

