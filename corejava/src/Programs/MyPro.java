package Programs;

	class Myprint {

		public  static void prints()
		{
			System.out.println("print alphabet uppercase");
			for (int i=65;i<=90;i++) {
				System.out.println((char)(i+32));
			}
			for (int i=97;i<=122;i++) {
				System.out.println((char)(i-32));
		}
	}
	}
				public class MyPro {
					public static void main(String[] args) {
						Myprint.prints();
					}
				}
				


