
class MyThread extends Thread {

    boolean suspendFlag = false;

    synchronized void suspendThread() {
        suspendFlag = true;
    }

    synchronized void resumeThread() {
        suspendFlag = false;
        notifyAll();
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {

            synchronized (this) {
                while (suspendFlag) {
                    try {
                        wait();
                    }
                    catch (InterruptedException e) {
                        return;
                    }
                }
            }

            System.out.println(i);

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                return;
            }
        }
    }
}

class Demo {
    public static void main(String[] args)
            throws InterruptedException {

        MyThread t = new MyThread();

        t.start();

        Thread.sleep(1500);

        t.suspendThread();
        System.out.println("Thread Suspended");

        Thread.sleep(2000);

        t.resumeThread();
        System.out.println("Thread Resumed");
    }
}
