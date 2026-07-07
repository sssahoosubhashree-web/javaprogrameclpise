package MultiThreading;

public class MyTask {
	

		public static void main(String[] args) {
			
			for(int i=1;i<=10;i++) {
				try {
					Thread.sleep(2000);
					System.out.println(i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
			System.out.println("=========================================");
			for(int i=65;i<=90;i++) {
				try {
					Thread.sleep(2000);
					System.out.println((char)i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
			
			System.out.println("=========================================");
			for(int i=1;i<=10;i++) {
				try {
					Thread.sleep(2000);
					System.out.println("2 x "+i+" = "+(2*i));
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		}
		

	}


