package Assignment;

public class car1 {
	String brand;
	double cost;
	public void exchange(car1 a)
	{
	a.brand="maruti";
	a.cost=250000.00;
	
}
	public static void main(String[]args)
	{
		car1 c=new car1();
		c.brand="audi";
		c.cost=2500000.00;
		System.out.println(c.brand);
		System.out.println(c.cost);
		c.exchange(c);
		System.out.println(c.brand);
		System.out.println(c.cost);
	}
}