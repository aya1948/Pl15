package admin;

import utils.*;
import java.util.List;

public class AdminService {
    
    public void manageUsers() {
        System.out.println("\n=== User Management ===");
        
        while (true) {
            System.out.println("\n1. View All Users");
            System.out.println("2. Add New User");
            System.out.println("3. Delete User");
            System.out.println("4. Back to Main Menu");
            
            int choice = utils.Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    addNewUser();
                    break;
                case 3:
                    deleteUser();
                    break;
                case 4:
                    return;
            }
        }
    }
    
    private void viewAllUsers() {
        System.out.println("\n=== All Users ===");
        
        List<String> userLines = FileUtil.readAllLines(Constants.USERS_FILE);
        
        System.out.println("Username\tRole\t\tVehicle Plate");
        System.out.println("--------------------------------------------");
        
        for (String line : userLines) {
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                String username = parts[0].trim();
                String role = parts[2].trim();
                String vehiclePlate = parts.length > 3 ? parts[3].trim() : "N/A";
                
                System.out.printf("%-10s\t%-15s\t%s\n", username, role, vehiclePlate);
            }
        }
        
        System.out.println("\nTotal Users: " + userLines.size());
    }
    
    private void addNewUser() {
        System.out.println("\n=== Add New User ===");
        
        String username = utils.Validator.getStringInput("Username: ", 3);
        String password = utils.Validator.getStringInput("Password: ", 3);
        
        System.out.println("Select Role:");
        System.out.println("1. Admin");
        System.out.println("2. Customer");
        System.out.println("3. Entry Operator");
        System.out.println("4. Exit Operator");
        
        int roleChoice = utils.Validator.getIntInput("Enter choice: ", 1, 4);
        String role = "";
        String vehiclePlate = "";
        
        switch (roleChoice) {
            case 1:
                role = Constants.ROLE_ADMIN;
                break;
            case 2:
                role = Constants.ROLE_CUSTOMER;
                vehiclePlate = utils.Validator.getStringInput("Vehicle Plate Number: ", 2);
                break;
            case 3:
                role = Constants.ROLE_ENTRY_OPERATOR;
                break;
            case 4:
                role = Constants.ROLE_EXIT_OPERATOR;
                break;
        }
        
        boolean success = auth.AuthService.register(username, password, role, vehiclePlate);
        
        if (success) {
            System.out.println("✅ User added successfully!");
        } else {
            System.out.println("❌ Username already exists!");
        }
    }
    
    private void deleteUser() {
        System.out.println("\n=== Delete User ===");
        
        String username = utils.Validator.getStringInput("Enter username to delete: ");
        
        List<String> userLines = FileUtil.readAllLines(Constants.USERS_FILE);
        boolean found = false;
        
        for (int i = 0; i < userLines.size(); i++) {
            String[] parts = userLines.get(i).split(",");
            if (parts.length > 0 && parts[0].trim().equals(username)) {
                userLines.remove(i);
                found = true;
                break;
            }
        }
        
        if (found) {
            FileUtil.writeAllLines(Constants.USERS_FILE, userLines);
            System.out.println("✅ User deleted successfully!");
        } else {
            System.out.println("❌ User not found!");
        }
    }
    
    public void manageParkingSpots() {
        System.out.println("\n=== Parking Spots Management ===");
        
        while (true) {
            System.out.println("\n1. View All Spots");
            System.out.println("2. Add New Spot");
            System.out.println("3. Delete Spot");
            System.out.println("4. Back to Main Menu");
            
            int choice = utils.Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    viewAllSpots();
                    break;
                case 2:
                    addNewSpot();
                    break;
                case 3:
                    deleteSpot();
                    break;
                case 4:
                    return;
            }
        }
    }
    
    private void viewAllSpots() {
        operator.EntryOperatorService operatorService = new operator.EntryOperatorService();
        operatorService.viewAllSpots();
    }
    
    private void addNewSpot() {
        System.out.println("\n=== Add New Parking Spot ===");
        
        String spotId = utils.Validator.getStringInput("Enter Spot ID (e.g., SPOT11): ");
        spotId = spotId.toUpperCase();
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length > 0 && parts[0].trim().equalsIgnoreCase(spotId)) {
                System.out.println("❌ Spot ID already exists!");
                return;
            }
        }
        
        FileUtil.appendLine(Constants.SPOTS_FILE, spotId + ",false,");
        System.out.println("✅ Parking spot added successfully!");
    }
    
    private void deleteSpot() {
        System.out.println("\n=== Delete Parking Spot ===");
        
        String spotId = utils.Validator.getStringInput("Enter Spot ID to delete: ");
        spotId = spotId.toUpperCase();
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        boolean found = false;
        
        for (int i = 0; i < spotLines.size(); i++) {
            String[] parts = spotLines.get(i).split(",");
            if (parts.length >= 2 && parts[0].trim().equals(spotId)) {
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                if (isOccupied) {
                    System.out.println("❌ Cannot delete occupied spot!");
                    return;
                }
                spotLines.remove(i);
                found = true;
                break;
            }
        }
        
        if (found) {
            FileUtil.writeAllLines(Constants.SPOTS_FILE, spotLines);
            System.out.println("✅ Spot deleted successfully!");
        } else {
            System.out.println("❌ Spot not found!");
        }
    }
    
    public void viewReports() {
        System.out.println("\n=== Reports ===");
        
        while (true) {
            System.out.println("\n1. Revenue Report");
            System.out.println("2. Parked Cars Report");
            System.out.println("3. Spot Utilization Report");
            System.out.println("4. Back to Main Menu");
            
            int choice = utils.Validator.getIntInput("Enter choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    revenueReport();
                    break;
                case 2:
                    parkedCarsReport();
                    break;
                case 3:
                    spotUtilizationReport();
                    break;
                case 4:
                    return;
            }
        }
    }
    
    private void revenueReport() {
        System.out.println("\n=== Revenue Report ===");
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        double totalRevenue = 0;
        int paidTickets = 0;
        
        for (String line : ticketLines) {
            String[] parts = line.split(",");
            if (parts.length >= 7) {
                boolean isPaid = Boolean.parseBoolean(parts[6].trim());
                if (isPaid) {
                    double amount = Double.parseDouble(parts[5].trim());
                    totalRevenue += amount;
                    paidTickets++;
                }
            }
        }
        
        System.out.println("Total Revenue: $" + String.format("%.2f", totalRevenue));
        System.out.println("Paid Tickets: " + paidTickets);
        System.out.println("Total Tickets: " + ticketLines.size());
        System.out.println("Collection Rate: " + 
            String.format("%.1f", (paidTickets * 100.0 / ticketLines.size())) + "%");
    }
    
    private void parkedCarsReport() {
        System.out.println("\n=== Currently Parked Cars ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        int parkedCount = 0;
        
        System.out.println("Spot ID\t\tTicket ID\t\tVehicle Plate\t\tEntry Time");
        System.out.println("------------------------------------------------------------------------");
        
        for (String spotLine : spotLines) {
            String[] spotParts = spotLine.split(",");
            if (spotParts.length >= 3) {
                boolean isOccupied = Boolean.parseBoolean(spotParts[1].trim());
                if (isOccupied) {
                    String ticketId = spotParts[2].trim();
                    
                    for (String ticketLine : ticketLines) {
                        String[] ticketParts = ticketLine.split(",");
                        if (ticketParts.length >= 7 && 
                            ticketParts[0].trim().equals(ticketId) &&
                            !Boolean.parseBoolean(ticketParts[6].trim())) { // Not paid
                            
                            parkedCount++;
                            System.out.printf("%-10s\t%-15s\t%-15s\t%s\n",
                                spotParts[0].trim(),
                                ticketId,
                                ticketParts[2].trim(),
                                ticketParts[3].trim());
                            break;
                        }
                    }
                }
            }
        }
        
        if (parkedCount == 0) {
            System.out.println("No cars currently parked.");
        } else {
            System.out.println("\nTotal Parked Cars: " + parkedCount);
        }
    }
    
    private void spotUtilizationReport() {
        System.out.println("\n=== Spot Utilization Report ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        int totalSpots = spotLines.size();
        int occupiedSpots = 0;
        
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                if (isOccupied) {
                    occupiedSpots++;
                }
            }
        }
        
        System.out.println("Total Spots: " + totalSpots);
        System.out.println("Occupied Spots: " + occupiedSpots);
        System.out.println("Available Spots: " + (totalSpots - occupiedSpots));
        System.out.println("Utilization Rate: " + 
            String.format("%.1f", (occupiedSpots * 100.0 / totalSpots)) + "%");
    }
    
    public void viewAllTickets() {
        System.out.println("\n=== All Tickets ===");
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        
        System.out.println("Ticket ID\tSpot\tVehicle\t\tEntry Time\t\tStatus\tAmount");
        System.out.println("----------------------------------------------------------------------------");
        
        for (String line : ticketLines) {
            String[] parts = line.split(",");
            if (parts.length >= 7) {
                String status = Boolean.parseBoolean(parts[6].trim()) ? "Paid" : "Active";
                String amount = parts[5].trim();
                
                System.out.printf("%-10s\t%-5s\t%-10s\t%-20s\t%-6s\t$%s\n",
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim(),
                    status,
                    amount);
            }
        }
        
        System.out.println("\nTotal Tickets: " + ticketLines.size());
    }
}