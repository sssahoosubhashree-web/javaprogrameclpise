package Inheritance;

 class Dog {
	 
	 	String name;
	 	int cost;
	 	String breed="German dog";
	 	

	 	public Dog(int cost) {
	         this("Ruby");
	         System.out.println("Cost constructor");
	 		this.cost = cost;
	 	}

	 	public Dog(String name) {
	 		System.out.println("Name constructor");
	 		this.name = name;
	 	}

	 	public Dog(String name, int cost) {

	 		this.name = name;
	 		this.cost = cost;
	 	}

	 	public Dog() {
	 		this(1000);
	 		System.out.println("Dog object is created");
	 	}
//@Override
	 	public void bark() {
	 		System.out.println("dog is barks loudly");
	 	}
	 }

	 class puppy extends Dog {
	 	public puppy() {
	 		super();
	 		System.out.println("puppy object created");
	}
	 }

	 public class Kennel {
	 	public static void main(String[] args) {
	 		puppy p = new puppy();
	 		p.bark();
	 		System.out.println(p.breed);
	 	}
	 }