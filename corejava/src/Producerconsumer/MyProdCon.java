package Producerconsumer;
class Producer extends Thread {
	Queue q;
	
	public Producer(Queue k) {
		q = k;
	}
	@Override
	public void run() {
		int i = 0;
		for (;;) {
			q.store(i++);
		}
	}
	
}
class Queue {
	int x;

	public void store(int j) {
		x = j;
		try {
			System.out.println("Producer Produced " + x);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void retrieve() {
		try {
			System.out.println("Consumer consumed " + x);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

class Consumer extends Thread {
	Queue b;

	public Consumer(Queue q) {
		b = q;
	}

	@Override
	public void run() {
		for (;;) {
			b.retrieve();
		}
	}

}
public class MyProdCon{

	public static void main(String[] args) {
		
		Queue q = new Queue();
		Producer producer = new Producer(q);
		Consumer consumer = new Consumer(q);
		producer.start();
		consumer.start();
	}
}