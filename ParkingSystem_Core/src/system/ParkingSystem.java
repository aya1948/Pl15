package system;

import auth.AuthService;

public class ParkingSystem {
    public static void main(String[] args) {
        System.out.println("=== Parking Management System ===");
        System.out.println("Initializing system...");
        
        // Create default admin and spots if not exist
        AuthService.createDefaultAdmin();
        
        // Start menu system
        MenuSystem menuSystem = new MenuSystem();
        menuSystem.showMainMenu();
    }
}