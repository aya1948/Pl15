package operator;

import utils.*;
import java.util.List;

public class EntryOperatorService {
    
    public void viewAvailableSpots() {
        System.out.println("\n=== Available Parking Spots ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        int availableCount = 0;
        int totalCount = 0;
        
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                totalCount++;
                String spotId = parts[0].trim();
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                
                if (!isOccupied) {
                    availableCount++;
                    System.out.println("✅ " + spotId + " - Available");
                } else {
                    String occupiedBy = parts.length >= 3 ? parts[2].trim() : "";
                    System.out.println("❌ " + spotId + " - Occupied (Ticket: " + occupiedBy + ")");
                }
            }
        }
        
        System.out.println("\n📊 Summary:");
        System.out.println("Total Spots: " + totalCount);
        System.out.println("Available: " + availableCount);
        System.out.println("Occupied: " + (totalCount - availableCount));
    }
    
    public void adviseFreeSpot() {
        System.out.println("\n=== Advise Free Spot ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                if (!isOccupied) {
                    String spotId = parts[0].trim();
                    System.out.println("💡 Advise customer to use Spot: " + spotId);
                    return;
                }
            }
        }
        
        System.out.println("❌ No free spots available!");
    }
    
    public void viewAllSpots() {
        System.out.println("\n=== All Parking Spots ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        
        System.out.println("Spot ID\t\tStatus\t\tTicket ID");
        System.out.println("----------------------------------------");
        
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                String spotId = parts[0].trim();
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                String status = isOccupied ? "Occupied" : "Available";
                String ticketId = parts.length >= 3 && !parts[2].trim().isEmpty() ? 
                                 parts[2].trim() : "N/A";
                
                System.out.printf("%-10s\t%-12s\t%s\n", spotId, status, ticketId);
            }
        }
    }
}