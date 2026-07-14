class RunDemo implements Runnable {
    private Thread t;
    private String threadName;

    RunDemo(String name) {
        threadName = name;
        System.out.println("Creating " + threadName);
    }

    public void run() {
        System.out.println("Running " + threadName);
        try {
            for (int i = 4; i > 0; i--) {
                System.out.println("Thread: " + threadName + ", " + i);
                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread " + threadName + "interrupted ");
        }
        System.out.println("Thread " + threadName + " exiting.");
    }

    public void start() {
        System.out.println("Starting " + threadName);
        if (t == null) {
            t = new Thread(this, threadName);
            t.start();
        }
    }
}

public class TestThred {
    public static void main(String[] args) {
        RunDemo r1 = new RunDemo("Thread-1");
        r1.start();
        RunDemo r2 = new RunDemo("Thread-2");
        r2.start();
    }
}
