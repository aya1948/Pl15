package models;

public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password, "ADMIN");
    }
    
    @Override
    public void showMenu() {
        System.out.println("\n=== Admin Dashboard ===");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Parking Spots");
        System.out.println("3. View Reports");
        System.out.println("4. View All Tickets");
        System.out.println("5. Logout");
    }
}