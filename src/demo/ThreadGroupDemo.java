package demo;

public class ThreadGroupDemo {
	public static void main(String[] args) {
		ThreadGroup group = new ThreadGroup("MyGroup");

		Thread t1 = new Thread(group, () -> {
			System.out.println("Thread 1 in group: " + Thread.currentThread().getThreadGroup().getName());
		});

		Thread t2 = new Thread(group, () -> {
			System.out.println("Thread 2 in group: " + Thread.currentThread().getThreadGroup().getName());
		});

		t1.start();
		t2.start();

		System.out.println("Active threads in group: " + group.activeCount());
	}
}
