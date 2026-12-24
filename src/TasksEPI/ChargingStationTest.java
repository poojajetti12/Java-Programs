
package TasksEPI;

// Parent Class
class ChargingStationNew {

    private int stationId;
    private String location;
    private double chargingRate;
    private boolean available;

    public ChargingStationNew(int stationId, String location,
            double chargingRate, boolean available) {

        this.stationId = stationId;
        this.location = location;
        this.chargingRate = chargingRate;
        this.available = available;
    }

    public int getStationId() {
        return stationId;
    }

    public String getLocation() {
        return location;
    }

    public double getChargingRate() {
        return chargingRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setChargingRate(double chargingRate) {
        if (chargingRate > 0) {
            this.chargingRate = chargingRate;
        } else {
            System.out.println("Invalid charging rate!");
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayDetails() {
        System.out.println("Station ID: " + stationId);
        System.out.println("Location: " + location);
        System.out.println("Charging Rate: " + chargingRate);
        System.out.println("Available: " + available);
    }

    public void calculateCharging(double units) {
        System.out.println("General charging calculation");
    }
}

// Child Class 1
class FastChargerNew extends ChargingStationNew {

    public FastChargerNew(int stationId, String location,
            double chargingRate, boolean available) {

        super(stationId, location, chargingRate, available);
    }

    @Override
    public void calculateCharging(double units) {

        if (!isAvailable() || units <= 0) {
            System.out.println("Charger unavailable or invalid units!");
            return;
        }

        double time = units / getChargingRate();
        double cost = units * 12;

        System.out.println("\n--- FAST CHARGER ---");
        System.out.println("Charging Time: " + time + " hours");
        System.out.println("Billing Cost: Rs." + cost);
    }
}

// Child Class 2
class UltraFastChargerNew extends ChargingStationNew {

    public UltraFastChargerNew(int stationId, String location,
            double chargingRate, boolean available) {

        super(stationId, location, chargingRate, available);
    }

    @Override
    public void calculateCharging(double units) {

        if (!isAvailable() || units <= 0) {
            System.out.println("Charger unavailable or invalid units!");
            return;
        }

        double time = units / getChargingRate();
        double cost = units * 18;

        System.out.println("\n--- ULTRA FAST CHARGER ---");
        System.out.println("Charging Time: " + time + " hours");
        System.out.println("Billing Cost: Rs." + cost);
    }
}

// Child Class 3
class WirelessChargerNew extends ChargingStationNew {

    public WirelessChargerNew(int stationId, String location,
            double chargingRate, boolean available) {

        super(stationId, location, chargingRate, available);
    }

    @Override
    public void calculateCharging(double units) {

        if (!isAvailable() || units <= 0) {
            System.out.println("Charger unavailable or invalid units!");
            return;
        }

        double effectiveRate = getChargingRate() * 0.90;
        double time = units / effectiveRate;
        double cost = units * 15;

        System.out.println("\n--- WIRELESS CHARGER ---");
        System.out.println("Charging Time: " + time + " hours");
        System.out.println("Billing Cost: Rs." + cost);
    }
}

// Main Class
public class ChargingStationTest {

    public static void main(String[] args) {

        ChargingStationNew station1 =
            new FastChargerNew(101, "Hyderabad", 50, true);

        station1.displayDetails();
        station1.calculateCharging(100);

        ChargingStationNew station2 =
            new UltraFastChargerNew(102, "Chennai", 150, true);

        station2.displayDetails();
        station2.calculateCharging(300);

        ChargingStationNew station3 =
            new WirelessChargerNew(103, "Bangalore", 20, true);

        station3.displayDetails();
        station3.calculateCharging(400);
    }
}

