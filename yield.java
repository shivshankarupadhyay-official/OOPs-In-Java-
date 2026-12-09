// yield method in java


class A extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                Thread.currentThread().getName() + " : " + i
            );

            Thread.yield();
        }
    }
}

class Demo {
    public static void main(String[] args) {

        A t1 = new A();
        A t2 = new A();

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        t1.start();
        t2.start();
    }
}

