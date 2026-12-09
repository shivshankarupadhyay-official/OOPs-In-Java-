// Is Alive method checks if the player is alive or not

class A extends Thread{
    public void run(){
        System.out.println("IsAllive method program...!");

    }
}
class B{
    public static void main(String[] args){
        A t1 = new A();
        A t2 = new A();
        

        t1.start();
        System.out.println(t1.isAlive());
        t2.start();
        
    }
}