package demo;

public class YieldDemo extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(getName() + " running: " + i);
            Thread.yield(); 
        }
    }
    public static void main(String[] args) {
    	YieldDemo y1=new YieldDemo();
    	y1.start();
    	YieldDemo y2=new YieldDemo();
    	y2.start();
    }
}

