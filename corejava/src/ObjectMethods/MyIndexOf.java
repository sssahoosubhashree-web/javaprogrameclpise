package ObjectMethods;
import java.util.Scanner;

public class MyIndexOf {

	public static void main(String[] args) {
//		String s="ROOMAN";
//		System.out.println(s.indexOf('O'));
//		System.out.println(s.indexOf('A'));
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=scan.next();
		System.out.println("Enter Char to be found:");
		char c=scan.next().charAt(0);
		int index= -1;
		for(int i=0;i<s.length();i++) {
			if(c==s.charAt(i)) {
				index = i;
				break;
				//return;
			}
		}
		System.out.println(index);
		//System.out.println("-1");
		

	}

}


