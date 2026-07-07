package A;
public class ABC{//class cannot be private or protected
	private  int a;
	int b;
	protected int c;
	public int d;
	public void m1() {//methods can be all four access modifiers
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
}

class EFG extends ABC{

		@Override
		public void m1() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);

	}

}
