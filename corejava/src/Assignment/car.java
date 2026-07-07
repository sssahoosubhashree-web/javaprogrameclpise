package Assignment;

public class car {
	String brand;
	double cost;
	public static void main(String[] args) {
		car c=new car();
		c.brand="BMW";
		c.cost=25000000.66;
		car b;
		b=c;
		System.out.println(c.brand);
		System.out.println(c.cost);
		System.out.println(b.brand);
		System.out.println(b.cost);
		b.brand="NANO";
		b.cost=250000.00;
		System.out.println(c.brand);
		System.out.println(c.cost);
	}

}
