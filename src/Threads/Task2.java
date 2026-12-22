package Threads;
class Restaurant {
    boolean foodReady = false;
    synchronized void waitForFood(String waiterName) {
        try {
            System.out.println(waiterName + " is waiting for food...");
            while (!foodReady) {
                wait();
            }
            System.out.println(waiterName + " received the food.");
            System.out.println(waiterName + " is serving the customer.");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
    synchronized void prepareFood() {
        try {
            System.out.println("Chef is preparing food...");
            Thread.sleep(2000);
            foodReady = true;
            System.out.println("Chef has prepared the food.");
            notifyAll();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
class Waiter extends Thread {
    Restaurant restaurant;
    String waiterName;

    Waiter(Restaurant restaurant, String waiterName) {
        this.restaurant = restaurant;
        this.waiterName = waiterName;
    }
    public void run() {
        restaurant.waitForFood(waiterName);
    }
}
class Chef extends Thread {
    Restaurant restaurant;

    Chef(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
    public void run() {
        restaurant.prepareFood();
    }
}
public class Task2{
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        Waiter w1 = new Waiter(restaurant, "Waiter 1");
        Waiter w2 = new Waiter(restaurant, "Waiter 2");
        Waiter w3 = new Waiter(restaurant, "Waiter 3");

        Chef chef = new Chef(restaurant);

        w1.start();
        w2.start();
        w3.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        chef.start();
    }
}

