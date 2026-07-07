package MultiThreading;
	import java.util.Scanner;

	class TaskMT extends Thread{
		public void run() {
			
			String name = Thread.currentThread().getName();
			if(name.equals("printnum")) {
				printNumber();
			}
			else if(name.equals("printchar")) {
				printChar();
			}
			else {
				addition();
			}
			
		}

		public void printNumber() {

			for (int i = 1; i <= 10; i++) {
				try {
					Thread.sleep(1000);
					System.out.println(i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}

		}

		public void addition() {

			try {
				Thread.sleep(1000);
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter a:");
				int a = sc.nextInt();
				System.out.println("Enter b:");
				int b = sc.nextInt();
				int c = a + b;
				System.out.println(c);
				sc.close();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

		public void printChar() {

			try {
				Thread.sleep(1000);
				for (int i = 65; i <= 90; i++) {
					try {
						Thread.sleep(2000);
						System.out.println((char) i);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

	}

	public class MyTaskMT {

		public static void main(String[] args) {

			TaskMT t1 = new TaskMT();
			TaskMT t2 = new TaskMT();
			TaskMT t3 = new TaskMT();
			t1.setName("printnum");
			t2.setName("printchar");
			t3.setName("add");
			t1.start();
			t2.start();
			t3.start();
			
		}

	}

