package Constructor;

class Bike1{
	String name;
	double mileage;
	int  model;
	
	public Bike1(String name)
	{
		this();
		this.name =name;
		System.out.println("inside name costructor");
	}
	public Bike1(double mileage) {
		this.mileage=mileage;
		System.out.println("inside mileage cpstructor");
	}
	public Bike1()
	{
	 this(2025);
		System.out.println("inside default constreuctor");
	}
	public String getName() {
		return name;
	}
	 public double getmileage() {
		return mileage;
	}
	 public int getmodel() {
		 return model;
	 }
}
public class Bike{
	public static void main(String[] args) {
		Bike1 b=new Bike1("Bullet");
	}	
}


