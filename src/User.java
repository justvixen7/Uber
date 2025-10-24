public class User {
   int id;
   String fullName;
   String location;
   double balance;
   double distance;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
    @Override
    public String toString() {
        return "user{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", location='" + location + '\'' +
                ", balance=" + balance +
                ", distance=" + distance +
                '}';
    }

    public User(int id, String fullName, String location, double balance, double distance) {
        this.id = id;
        this.fullName = fullName;
        this.location = location;
        this.balance = balance;
        this.distance = distance;
    }

    public boolean deductBalance(double totalPrice) {
        return false;
    }
}
