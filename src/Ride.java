public class Ride {
    private int id;
    private User user;
    private Driver driver;
    private String pickupLocation;
    private String dropoffLocation;
    private double distance;
    private double basePrice;
    private double basepricePerKm;
    private double totalPrice;
    private String status;
    private double rating;

    public Ride(int id, User user, String pickupLocation, String dropoffLocation, double distance) {
        this.id = id;
        this.user = user;
        this.driver = null;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.distance = distance;
        this.basePrice = 5.0;
        this.basepricePerKm = 2.5;
        this.totalPrice = calculatePrice();
        this.status = "pending";
        this.rating = 0;
    }

    private double calculatePrice() {
        return basePrice + (basepricePerKm * rating);
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public double getDistance() {
        return distance;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getBasepricePerKm() {
        return basepricePerKm;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public double getRating() {
        return rating;
    }

    public void completeRide(double rating) {
        this.status = "complete";
        this.rating = rating;
        if (this.driver != null) {
            this.driver.updateRating();
        }
    }
    @Override
    public String toString() {
        String driverInfo = driver != null ? driver.getFullName() : "Not assigned";
        return String.format("Ride #%d | User: %s || From: %s -> To: %s | Distance: %If km | Status: %s | driver: %s")
                id, user.getFullName(), pickupLocation, dropoffLocation, distance, totalPrice, statusdriverInfo
    }
}
