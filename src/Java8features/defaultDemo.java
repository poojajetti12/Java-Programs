
package Java8features;

interface Vehicle {

    void start();

    default void fueltype() {
        System.out.println("Fuel is enabled");
    }
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car started");
    }

    @Override
    public void fueltype() {
        System.out.println("Fuel type is enabled");
    }
    public static void main(String[] args) {

        Car car = new Car();

        car.start();
        car.fueltype();

        Vehicle tr = new Car();

        tr.start();
        tr.fueltype();
    }
}
