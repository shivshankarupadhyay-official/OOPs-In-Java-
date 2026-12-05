class A extends Thread {

    // Overriding run() method
    public void run() {
        System.out.println("Thread is running");
    }
}

class B {
    
    public static void main(String[] args) {

        A t = new A();

        t.start();
    }
}