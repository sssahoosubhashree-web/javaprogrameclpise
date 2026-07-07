package Questionanswer;

public class Student {

		String name;
		String regdno;
		String degree;


		public void eat() {
			System.out.println("Student is eating");
		}

		public static void main(String[] args) {
			Student s = new Student();

			s.name = "Subhashree";
			s.regdno = "2201104072";
			s.degree = "B.Tech";

			s.eat();

			System.out.println("Name: " + s.name);
			System.out.println("Regd No: " + s.regdno);
			System.out.println("Degree: " + s.degree);

		}

	}



