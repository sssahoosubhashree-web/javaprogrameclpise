package ObjectMethods;
import java.util.Comparator;
import java.util.TreeSet;
 class Employee5 implements Comparable<Employee5>{
	String name;
	int age;
    String Id;
    
	
	public int getAge() {
		return age;
	}

	public String getId() {
		return Id;
	}



	public String getName() {
		return name;
	}

	public Employee5(String name, int age,String Id) {
		this.name = name;
		this.age = age;
		this.Id=Id;
	}
	
	@Override
	public String toString() {
		return "Employee5 [name=" + name + ", age=" + age + ", Id=" + Id + "]";
	}
	@Override
	public int compareTo(Employee5 o) {
		// TODO Auto-generated method stub
		return this.getName().compareTo(o.getName());
	}
}
class AgeComparator implements  Comparator<Employee5>{
	@Override
	public int compare(Employee5 o1,Employee5  o2) {
		return -Integer.compare(o1.age, o2.age);
	}
}
class Idcomparator implements Comparator<Employee5>{

	@Override
	public int compare(Employee5 o1, Employee5 o2) {
		// TODO Auto-generated method stub
		return +o1.getId().compareTo(o2.getId());
	}
	
}
public class Problem12 {
	public static void main(String[] args) {
		AgeComparator ageComparator =new AgeComparator();
		Idcomparator IdComparator =new Idcomparator();
//		TreeSet<Employee5> emp = new TreeSet<Employee5>(IdComparator);
	TreeSet<Employee5> emp = new TreeSet<Employee5>((Employee5 o1,Employee5 o2)->Integer.compare(o1.age, o2.age));
		emp.add(new Employee5("Nabin", 22,"EA1001"));
		emp.add(new Employee5("Aman", 21,"EA1002"));
		emp.add(new Employee5("Omm", 24,"EA1003"));
		emp.add(new Employee5("Bishnu", 23,"EA1004"));
		emp.add(new Employee5("Chinmaya", 25,"EA1005"));
		System.out.println(emp);
		
	}
}


