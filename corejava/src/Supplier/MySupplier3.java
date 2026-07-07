package Supplier;
import java.util.function.Supplier;
//generate the password such that even place have char
public class MySupplier3 {
	public static void main(String[] args) {
		String symbols = "!@#$%&ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		Supplier<Character> s = () -> symbols.charAt((int) (Math.random() * symbols.length()));
		Supplier<Integer> d = () -> (int) (Math.random() * 10);
//		String pwd = "";
		String pass="";
//	for (int i = 1; i <= 8; i++) {
		for (int i = 1; i <= 4; i++) {
			/*if (i % 2 == 0) {
				pwd = pwd + s.get();
			} else {
				pwd = pwd + d.get();
*/		
			
		
		pass=pass+d.get();
		pass=pass+s.get();

		}
//		System.out.println(pwd);
		System.out.println(pass);
	}

}


