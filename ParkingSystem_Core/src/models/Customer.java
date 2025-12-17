package models;

public class Customer extends User {
    private String vehiclePlate;
    
    public Customer(String username, String password, String vehiclePlate) {
        super(username, password, "CUSTOMER");
        this.vehiclePlate = vehiclePlate;
    }
    
    public String getVehiclePlate() { return vehiclePlate; }
    
    @Override
    public void showMenu() {
        System.out.println("\n=== Customer Dashboard ===");
        System.out.println("1. Print Parking Ticket");
        System.out.println("2. Pay for Parking");
        System.out.println("3. View My Tickets");
        System.out.println("4. Logout");
    }
}