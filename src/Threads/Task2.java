
package Threads;

class Restaurant1 {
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

class Waiter1 extends Thread {
    Restaurant1 restaurant;
    String waiterName;

    Waiter1(Restaurant1 restaurant, String waiterName) {
        this.restaurant = restaurant;
        this.waiterName = waiterName;
    }

    public void run() {
        restaurant.waitForFood(waiterName);
    }
}

class Chef1 extends Thread {
    Restaurant1 restaurant;

    Chef1(Restaurant1 restaurant) {
        this.restaurant = restaurant;
    }

    public void run() {
        restaurant.prepareFood();
    }
}
public class Task2 {
    public static void main(String[] args) {

        Restaurant1 restaurant = new Restaurant1();

        Waiter1 w1 = new Waiter1(restaurant, "Waiter 1");
        Waiter1 w2 = new Waiter1(restaurant, "Waiter 2");
        Waiter1 w3 = new Waiter1(restaurant, "Waiter 3");

        Chef1 chef = new Chef1(restaurant);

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
