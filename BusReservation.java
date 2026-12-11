
class Bus {
    int seats = 1;

    synchronized void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " booked the seat.");
            seats--;
        } else {
            System.out.println(name + " - Seat Not Available.");
        }
    }
}

class Passenger extends Thread {
    Bus b;
    String name;

    Passenger(Bus b, String name) {
        this.b = b;
        this.name = name;
    }

    public void run() {
        b.bookSeat(name);
    }
}

public class BusReservation {
    public static void main(String[] args) {
        Bus b = new Bus();

        Passenger p1 = new Passenger(b, "Passenger 1");
        Passenger p2 = new Passenger(b, "Passenger 2");
        Passenger p3 = new Passenger(b, "Passenger 3");

        p1.start();
        p2.start();
        p3.start();
    }
}
