package demo;

public class LifeCycleDemo extends Thread {
	public void run() {
		System.out.println("Thread running...");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		}
		System.out.println("Thread finished...");
	}

	public static void main(String[] args) {
		LifeCycleDemo t1 = new LifeCycleDemo();
		System.out.println("New State: " + t1.getState());
		t1.start();
		System.out.println("After start: " + t1.getState()); 
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
		}
		System.out.println("State while sleeping: " + t1.getState()); 
	}
}
