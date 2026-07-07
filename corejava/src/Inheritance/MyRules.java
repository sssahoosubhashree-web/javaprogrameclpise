package Inheritance;
class Myparent{
	protected Animal add() {
	Animal a=new Animal();
  return a;
	}
	
//	public int add()
//{
//	int a=10,b=20;
//	System.out.println("a+b"+(a+b));
//		return(a+b); 
//	}
}
class Mychild extends Myparent{
//	@Override
//	public Animal add()
//	{
//		Animal a1=new Animal();
//		return a1;
//		
//
//
//public Tiger add() {
//	Tiger t = new Tiger();
//	return t;
//}
	public Lion add() {
		Lion t = new Lion();
		return t;
	}
//}
//		int a=100,b=200;
//	System.out.println("a+b"+(a+b));
//		return(a+b);
//	
}
class Animal{
	
}
class Lion extends Animal{
	
}
class Tiger extends Animal{
	
}
 
public class MyRules {
	public static void main(String[] args) {
		Mychild m=new Mychild();
		m.add();
	}

}
