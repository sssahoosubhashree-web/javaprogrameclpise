package MyInterface;
void m1();
public static final int A=25;{
	
}
class Alpha{
	public void m1() {
		System.out.println("m1() of Alpha");
	}
}

//public class Myinterf {
//	public abstract void m1();{
//		
//	}
//	class Alpha{
//		public void m1() { 
//			System.out.println("m1() of Alpha");
//		}
//	}
	class Myimpln extends Alpha implements Myinterf{
public static void main(String[] args) {
	System.out.println(Myinterf.A);
	Myinterf.A=30;
	System.out.println(Myinterf.A);
}
	}

}
