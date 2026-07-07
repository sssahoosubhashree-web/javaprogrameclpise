package Constructor;

class Auto1{
	String name;
	public Auto1(String name)
	{
		this.name=name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
}
public class Auto{
	public static void main(String[] args) {
		Auto1 a=new Auto1("Bajaj");
		a.setName("Tata");
		System.out.println(a.getName());
	}
}


