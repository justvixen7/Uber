public class Driver {
    private int id;
    private String fullname;
    private String location;
    private double balance;
    private boolean aviability;
    private double distance;
    private double rating;
    private int totalRides;

    public Driver(int id, String fullname, String location, double balance, boolean aviability, double distance, double rating, int totalRides) {
        this.id = id;
        this.fullname = fullname;
        this.location = location;
        this.balance = balance;
        this.aviability = aviability;
        this.distance = distance;
        this.rating = rating;
        this.totalRides = totalRides;
    }

    public int getId() {
        return id;
    }
    public String getFullName() {
        return fullname;
    }
    public String getLocation() {
        return location;
    }
    public double getBalance() {
        return balance;
    }
    public boolean isAviability() {
        return aviability;
    }
    public double getDistance() {
        return distance;
    }
    public double getRating() {
        return rating;
    }
    public int getTotalRides() {
        return totalRides;
    }



    public void setLocation(String location) {
        this.location = location;
    }
    public void setAviability(boolean aviability) {
        this.aviability = aviability;
    }
    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void addEarnings(double rating) {
        this.balance += rating;
    }

    public void updateRating(double newRating) {
        this.rating = ((this.rating + this.totalRides) + newRating) / (this.totalRides + 1);
        this.totalRides++;
    }

    @Override
    public String toString() {
        return String.format("Driver #%d; %s | Location %s | Balance: $%.2f", id, fullname, location, balance, rating, totalRides, aviability ? "Avialable" : "busy");
    }
}