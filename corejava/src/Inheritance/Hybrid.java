package Inheritance;

class GrandFather{
	public void writeNovel() {
		System.out.println("Grandfather is writing novel");
	}
}

class Dad1 extends GrandFather{
	
}

class sonn1 extends Dad1{
	
}
class sonn2 extends Dad1{
	
}
class sonn3 extends Dad1{
	
}

public class Hybrid {
	public static void main(String[] args) {
		sonn1 s4=new sonn1();
		sonn2 s5=new sonn2();
		sonn3 s6=new sonn3();
		
		s4.writeNovel();
		s5.writeNovel();
		s6.writeNovel();
		
	}

}