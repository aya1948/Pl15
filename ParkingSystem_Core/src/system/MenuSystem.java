package system;

import models.*;
import auth.*;
import admin.*;
import customer.*;
import operator.*;
import utils.*;

public class MenuSystem {
    
    public void showMainMenu() {
        while (true) {
            System.out.println("\n=== Parking Management System ===");
            System.out.println("1. Login");
            System.out.println("2. Register as Customer");
            System.out.println("3. Exit");
            
            int choice = Validator.getIntInput("Enter choice: ", 1, 3);
            
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    registerCustomer();
                    break;
                case 3:
                    System.out.println("Thank you for using Parking System. Goodbye!");
                    System.exit(0);
            }
        }
    }
    
    private void login() {
        System.out.println("\n=== Login ===");
        
        String username = Validator.getStringInput("Username: ");
        String password = Validator.getStringInput("Password: ");
        
        User user = AuthService.authenticate(username, password);
        
        if (user != null) {
            SessionManager.setCurrentUser(user);
            System.out.println("✅ Login successful! Welcome, " + username);
            showRoleMenu(user);
        } else {
            System.out.println("❌ Invalid username or password!");
        }
    }
    
    private void registerCustomer() {
        System.out.println("\n=== Register as Customer ===");
        
        String username = Validator.getStringInput("Username: ", 3);
        String password = Validator.getStringInput("Password: ", 3);
        String vehiclePlate = Validator.getStringInput("Vehicle Plate Number: ", 2);
        
        boolean success = AuthService.register(username, password, 
            Constants.ROLE_CUSTOMER, vehiclePlate);
        
        if (success) {
            System.out.println("✅ Registration successful! You can now login.");
        } else {
            System.out.println("❌ Username already exists!");
        }
    }
    
    private void showRoleMenu(User user) {
        String role = user.getRole();
        
        switch (role) {
            case Constants.ROLE_ADMIN:
                adminMenu((Admin) user);
                break;
            case Constants.ROLE_CUSTOMER:
                customerMenu((Customer) user);
                break;
            case Constants.ROLE_ENTRY_OPERATOR:
                entryOperatorMenu((EntryOperator) user);
                break;
            case Constants.ROLE_EXIT_OPERATOR:
                exitOperatorMenu((ExitOperator) user);
                break;
        }
    }
    
    private void adminMenu(Admin admin) {
        AdminService adminService = new AdminService();
        
        while (true) {
            admin.showMenu();
            int choice = Validator.getIntInput("Enter choice: ", 1, 5);
            
            switch (choice) {
                case 1:
                    adminService.manageUsers();
                    break;
                case 2:
                    adminService.manageParkingSpots();
                    break;
                case 3:
                    adminService.viewReports();
                    break;
                case 4:
                    adminService.viewAllTickets();
                    break;
                case 5:
                    SessionManager.logout();
                    System.out.println("Logged out successfully!");
                    return;
            }
        }
    }
    
    private void customerMenu(Customer customer) {
        CustomerService customerService = new CustomerService();
        
        while (true) {
            customer.showMenu();
            int choice = Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    customerService.printTicket(customer);
                    break;
                case 2:
                    customerService.payForParking(null);
                    break;
                case 3:
                    customerService.viewMyTickets(customer);
                    break;
                case 4:
                    SessionManager.logout();
                    System.out.println("Logged out successfully!");
                    return;
            }
        }
    }
    
    private void entryOperatorMenu(EntryOperator operator) {
        EntryOperatorService operatorService = new EntryOperatorService();
        
        while (true) {
            operator.showMenu();
            int choice = Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    operatorService.viewAvailableSpots();
                    break;
                case 2:
                    operatorService.adviseFreeSpot();
                    break;
                case 3:
                    operatorService.viewAllSpots();
                    break;
                case 4:
                    SessionManager.logout();
                    System.out.println("Logged out successfully!");
                    return;
            }
        }
    }
    
    private void exitOperatorMenu(ExitOperator operator) {
        ExitOperatorService operatorService = new ExitOperatorService();
        
        while (true) {
            operator.showMenu();
            int choice = Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    operatorService.calculateParkingHours();
                    break;
                case 2:
                    operatorService.processPayment();
                    break;
                case 3:
                    operatorService.viewRecentTickets();
                    break;
                case 4:
                    SessionManager.logout();
                    System.out.println("Logged out successfully!");
                    return;
            }
        }
    }
}