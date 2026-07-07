package Assignment;

public class Text {
	public static void main(String[] args) {
		int x=100;//100
		int y=x;//100
		System.out.println(x);
		System.out.println(y);
		y=200;
		System.out.println(x);//100//afterassignment
		System.out.println(y);//200//after assignment
	}

}
