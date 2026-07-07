package Consumer;

import java.util.ArrayList;
import java.util.function.Consumer;

record Student(String name,String gender,int age) {
}
public class MyConsumer2 {
	public static void main(String[] args) {
		ArrayList<Student> s=new ArrayList<>();
		s.add(new Student("Subhashree","female",22));
		s.add(new Student("mama","female",21));
		s.add(new Student("sita","female",20));
		s.add(new Student("Mamunu","female",23));
		Consumer<Student> c=(m)->{
			if(m.gender().equals("female")) {
				System.out.println(m.name());
				
			}
		};
		for(Student v:s) {
			c.accept(v);
		}
		
	}

}
