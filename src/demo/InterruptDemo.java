package demo;

public class InterruptDemo extends Thread {
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("Working: " + i);
				Thread.sleep(500);
			}
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted!");
		}
	}

	public static void main(String[] args) {
		InterruptDemo t1 = new InterruptDemo();
		t1.start();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		}
		t1.interrupt();
	}
}
