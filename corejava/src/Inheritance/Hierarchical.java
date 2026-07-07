package Inheritance;

class Dad {
	public void sing() {
		System.out.println("Dad is singing");
	}
}

class Son1 extends Dad {

}

class Son2 extends Dad {

}

class Son3 extends Dad {

}

public class Hierarchical {
	public static void main(String[] args) {
		Son1 s1 = new Son1();
		Son2 s2 = new Son2();
		Son3 s3 = new Son3();

		s1.sing();
		s2.sing();
		s3.sing();
	}
}