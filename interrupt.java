
class A extends Thread {

    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {

                System.out.println(i);

                Thread.sleep(1000);
            }
        }
        catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }
    }
}

class Demo {

    public static void main(String[] args) {

        A t = new A();

        t.start();

        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        t.interrupt();
    }
}
