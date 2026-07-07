package Inheritance;

class MyParents {
	public void write() {
		System.out.println("Parent is writing");
	}
}

class MyChild extends MyParents {

}

public class Singlelevel {
	public static void main(String[] args) {
		MyChild m = new MyChild();
		m.write();

	}

}
