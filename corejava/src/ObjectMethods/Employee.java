package ObjectMethods;

import java.util.Objects;

class Employee1 {
	String emp_id;
	String emp_name;
	double emp_salary;
	String emp_city;
	@Override
	public int hashCode() {
		return Objects.hash(emp_city, emp_id, emp_name, emp_salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee1 other = (Employee1) obj;
		return Objects.equals(emp_city, other.emp_city) && Objects.equals(emp_id, other.emp_id)
				&& Objects.equals(emp_name, other.emp_name)
				&& Double.doubleToLongBits(emp_salary) == Double.doubleToLongBits(other.emp_salary);
	}
}
 public class Employee{
	 public static void main(String[] args) {
		Employee1 e=new Employee1();
		e.emp_id="E110987";
		e.emp_name="subha";
		e.emp_salary=50000;
		e.emp_city="bbsr";
//		System.out.println(e);
		
		Employee1 e1=new Employee1();
		e1.emp_id="E110987";
		e1.emp_name="subha";
		e1.emp_salary=50000;
		e1.emp_city="bbsr";
		
		
		System.out.println(e==e1);
		System.out.println(e.equals(e1));
		System.out.println(e.hashCode());
		System.out.println(e1.hashCode());	
			}
 }

