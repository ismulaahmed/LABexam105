package yohoo;

public class Truck {
    private String plate;
    private String driver;

    public Truck(String plate, String driver) {
        this.plate = plate;
        this.driver = driver;
    }

    // toString method to display truck info
    @Override
    public String toString() {
        return "Truck Plate: " + plate + ", Driver: " + driver;
    }

    // Getters and Setters (optional)
    public String getPlate() {
        return plate;
    }

    public String getDriver() {
        return driver;
    }
}
