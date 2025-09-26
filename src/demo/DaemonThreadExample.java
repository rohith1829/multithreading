package demo;

public class DaemonThreadExample {
    public static void main(String[] args) {
        Thread autoSave = new Thread(() -> {
            while (true) {
                System.out.println("Auto-saving work in background...");
                try { Thread.sleep(2000); } catch (InterruptedException e) {}
            }
        });

        autoSave.setDaemon(true);
        autoSave.start();

        System.out.println("Main work started...");
        try { Thread.sleep(5000); } catch (InterruptedException e) {}
        System.out.println("Main work finished! Exiting program...");
    }
}
