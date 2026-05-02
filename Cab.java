import java.util.*;

//User as common
abstract class User {
    int userId, rating;
    String name, phone, role;

    User(int userId, String name, String phone, String role) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.role = role;
    }

    // abstract void profileView();

}

class Customer extends User {

    // ArrayList<Payment> payment=new ArrayList<>();
    ArrayList<Trip> trip = new ArrayList<>();

    Customer(int customerId, String name, String phone, String role) {
        super(customerId, name, phone, role);
    }

    void requestRide() {
        System.out.println("Ride requested successfully by " + name + ".");
    }

    void cancelRide() {
        System.out.println("Ride cancelled successfully by " + name + ".");
    }

    void rateDriver() {
        System.out.println("Driver rated successfully.");
    }

    void viewHistory() {
        System.out.println("Trip History for " + name + ":");
        if (trip.isEmpty()) {
            System.out.println("No trips found.");
        } else {
            for (Trip t : trip) {
                System.out.println("Trip " + t.tripId + ": " + t.pickup + " to " + t.drop + " [" + t.status + "]");
            }
        }
    }
    // void profileView(){};
}

class Driver extends User {
    ArrayList<VehicleDetails> vehicle = new ArrayList<>();
    // ArrayList<Payment> payment=new ArrayList<>();
    ArrayList<Trip> trip = new ArrayList<>();
    boolean isOnline = false;

    Driver(int driverId, String name, String phone, String role) {
        super(driverId, name, phone, "Driver");
    }
    // String vehicleNum=vehicle.number;

    void goOnline() {
        this.isOnline = true;
        System.out.println(name + " is now online.");
    }

    void goOffline() {
        this.isOnline = false;
        System.out.println(name + " is now offline.");
    }

    void acceptRide() {
    };

    void completeTrip() {

    };
    // void profileView(){};
}

class VehicleDetails {
    int id;
    String type, number;

    VehicleDetails(int id, String type, String number) {
        this.id = id;
        this.type = type;
        this.number = number;
    };

}

class Trip {

    int tripId, customerId, driverId;
    String pickup, drop, status, startTime, endTime;
    double fare;

    Trip(int tripId, int customerId, int driverId, String pickup, String drop, String startTime, String endTime,
            double fare, String status) {
        this.tripId = tripId;
        this.customerId = customerId;
        this.driverId = driverId;
        this.pickup = pickup;
        this.drop = drop;
        this.startTime = startTime;
        this.endTime = endTime;
        this.fare = fare;

    }

}

class Payment {
    // int paymentId;
    // double amount;
    // String paymentStatus;

    // Payment(int paymentId,double amount){
    // this.paymentId=paymentId;
    // this.amount =amount;
    // this.paymentStatus=paymentStatus;
    // }
}

public class Cab {
    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, User> user = new HashMap<>();
    static HashMap<Integer, Trip> trip = new HashMap<>();
    static ArrayList<Customer> customer = new ArrayList<>();
    static ArrayList<Driver> driver = new ArrayList<>();

    static int userId = 1;
static int tripId = 1;
    public static void main(String args[]) {
        int choice;
        do {

            System.out.println("1. Customer Login: ");
            System.out.println("2. Driver Login: ");
            System.out.println("3. Exit: ");
            System.out.println("Enter a choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    customerUser();
                    break;
                case 2:
                    driverUser();
                    break;
                default:
                    break;
            }
        } while (choice != 3);
    }

    static void customerUser() {
        int  rating;
        String name, phone, role;
        // int tripId, customerId, driverId;
    String pickup, drop, status, startTime, endTime;
    double fare;
        System.out.println("Enter your name: ");
        name = sc.next();
        System.out.println("Enter phone number: ");
        phone = sc.next();
        System.out.println("Enter a role(Customer/Driver): ");
        role = sc.next();

        user.put(userId, new Customer(userId, name, phone, role));
        userId++;
        System.out.println("Enter your trip pickup place: ");
        pickup = sc.next();
        System.out.println("Enter dropping place: ");
        drop = sc.next();
        System.out.println("Enter a start time: ");
        startTime = sc.next();
        System.out.println("Enter a end time: ");
        endTime = sc.next();
        status="Requested";
        trip.put(tripId, new Trip(tripId, userId - 1, 0, pickup, drop, startTime, endTime, 820, status));
        tripId++;
        // login();
        // trip.put(tripId,user,userId++,)
    }
    static void driverUser() {
        int rating;
        String name, phone, role;
        System.out.println("Enter your name: ");
        name = sc.next();
        System.out.println("Enter phone number: ");
        phone = sc.next();
        System.out.println("Enter a role(Customer/Driver): ");
        role = sc.next();

        user.put(userId, new Driver(userId, name, phone, role));
        userId++;
        
    }
}

// static void register(){
// login();// Since the precondition is to have an active customer in default
// int userId, rating;
// String name, phone,role;
// System.out.println("Enter your name: ");
// name=sc.next();
// System.out.println("Enter phone number: ");
// phone=sc.next();
// System.out.println("Enter a role(Customer/Driver): ");
// role=sc.next();
// if(role.equals("Customer")){
// user.put(userId,new Customer(userId, name, phone,role));
// userId++;
// login();
// }
// else{
// user.put(userId,new Driver(userId, name, phone,role));
// userId++;
// login();
// }

// };
// static void login(){
// System.out.println("Logged In...");

// };
