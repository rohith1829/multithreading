package demo;

class Shared {
	synchronized void produce() {
		System.out.println("Producer running...");
		try {
			wait();
		} catch (InterruptedException e) {
		}
		System.out.println("Producer resumed...");
	}

	synchronized void consume() {
		System.out.println("Consumer running...");
		notify();
	}
}

public class WaitNotifyDemo {
	public static void main(String[] args) {
		Shared s = new Shared();
		new Thread(s::produce).start();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
		}
		new Thread(s::consume).start();
	}
}
