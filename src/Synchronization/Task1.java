package Synchronization;

class Restaurant {
    boolean foodReady = false;
    synchronized void receiveOrder() {
        System.out.println(Thread.currentThread().getName()+"Waiter received customer order.");
        System.out.println(Thread.currentThread().getName()+"Checking whether food is ready...");
        while (!foodReady) {
            System.out.println("Food is not ready. Waiter is waiting...");
            try {
                wait();
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println(Thread.currentThread().getName()+"Waiter received notification.");
        System.out.println(Thread.currentThread().getName()+"Waiter is serving food to customer.");
    }
    synchronized void prepareFood() {

        System.out.println("Chef started preparing food...");

        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        foodReady = true;

        System.out.println("Chef: Food is ready!");

        notify();
    }
}
class Waiter extends Thread {
    Restaurant r;
    Waiter(Restaurant r) {
        this.r = r;
    }
    public void run() {
        r.receiveOrder();
    }
}
class Chef extends Thread {
    Restaurant r;
    Chef(Restaurant r) {
        this.r = r;
    }
    public void run() {
        r.prepareFood();
    }
}
public class Task1 {

    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        Waiter w = new Waiter(r);
        Chef c = new Chef(r);
        w.start();
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        c.start();
    }
}