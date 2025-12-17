package customer;

import models.*;
import utils.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CustomerService {
    
    public Ticket printTicket(Customer customer) {
        System.out.println("\n=== Print Parking Ticket ===");
        
        List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
        String availableSpot = null;
        
        for (String line : spotLines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                boolean isOccupied = Boolean.parseBoolean(parts[1].trim());
                if (!isOccupied) {
                    availableSpot = parts[0].trim();
                    break;
                }
            }
        }
        
        if (availableSpot == null) {
            System.out.println("❌ No parking spots available!");
            return null;
        }
        
        String ticketId = "TKT" + (System.currentTimeMillis() % 10000);
        Ticket ticket = new Ticket(ticketId, availableSpot, customer.getVehiclePlate());
        
        FileUtil.appendLine(Constants.TICKETS_FILE, ticket.toString());
        
        for (int i = 0; i < spotLines.size(); i++) {
            String[] parts = spotLines.get(i).split(",");
            if (parts[0].trim().equals(availableSpot)) {
                spotLines.set(i, availableSpot + ",true," + ticketId);
                break;
            }
        }
        FileUtil.writeAllLines(Constants.SPOTS_FILE, spotLines);
        
        System.out.println("✅ Ticket printed successfully!");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle: " + customer.getVehiclePlate());
        System.out.println("Spot: " + availableSpot);
        System.out.println("Entry Time: " + ticket.getEntryTime().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return ticket;
    }
    
    public void payForParking(String ticketId) {
        System.out.println("\n=== Pay for Parking ===");
        
        if (ticketId == null || ticketId.trim().isEmpty()) {
            ticketId = utils.Validator.getStringInput("Enter your Ticket ID: ");
        }
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        Ticket ticket = null;
        int ticketIndex = -1;
        
        for (int i = 0; i < ticketLines.size(); i++) {
            String[] parts = ticketLines.get(i).split(",");
            if (parts.length >= 7 && parts[0].trim().equals(ticketId.trim())) {
                ticket = new Ticket(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                                  parts[3].trim(), parts[4].trim(), 
                                  Double.parseDouble(parts[5].trim()),
                                  Boolean.parseBoolean(parts[6].trim()));
                ticketIndex = i;
                break;
            }
        }
        
        if (ticket == null) {
            System.out.println("❌ Ticket not found!");
            return;
        }
        
        if (ticket.isPaid()) {
            System.out.println("ℹ️ Ticket already paid.");
            System.out.println("Amount Paid: $" + String.format("%.2f", ticket.getAmountPaid()));
            return;
        }
        
        double amountDue = ticket.calculateAmountDue();
        
        System.out.println("Amount due: $" + String.format("%.2f", amountDue));
        System.out.println("Hours parked: " + ticket.getParkedHours());
        
        String confirm = utils.Validator.getStringInput("Confirm payment? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            ticket.setExitTime(LocalDateTime.now());
            ticket.setAmountPaid(amountDue);
            
            ticketLines.set(ticketIndex, ticket.toString());
            FileUtil.writeAllLines(Constants.TICKETS_FILE, ticketLines);
            
            List<String> spotLines = FileUtil.readAllLines(Constants.SPOTS_FILE);
            for (int i = 0; i < spotLines.size(); i++) {
                String[] parts = spotLines.get(i).split(",");
                if (parts.length >= 3 && parts[2].trim().equals(ticketId)) {
                    spotLines.set(i, parts[0].trim() + ",false,");
                    break;
                }
            }
            FileUtil.writeAllLines(Constants.SPOTS_FILE, spotLines);
            
            System.out.println("✅ Payment successful!");
            System.out.println("Thank you for using our parking service.");
            
            System.out.println("\n=== RECEIPT ===");
            System.out.println("Ticket ID: " + ticketId);
            System.out.println("Vehicle: " + ticket.getVehiclePlate());
            System.out.println("Spot: " + ticket.getSpotId());
            System.out.println("Entry Time: " + ticket.getEntryTime().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            System.out.println("Exit Time: " + ticket.getExitTime().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            System.out.println("Hours Parked: " + ticket.getParkedHours());
            System.out.println("Amount Paid: $" + String.format("%.2f", amountDue));
        } else {
            System.out.println("Payment cancelled.");
        }
    }
    
    public void viewMyTickets(Customer customer) {
        System.out.println("\n=== My Tickets ===");
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        boolean found = false;
        
        for (String line : ticketLines) {
            String[] parts = line.split(",");
            if (parts.length >= 3 && parts[2].trim().equals(customer.getVehiclePlate())) {
                found = true;
                Ticket ticket = new Ticket(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                                         parts[3].trim(), parts[4].trim(),
                                         Double.parseDouble(parts[5].trim()),
                                         Boolean.parseBoolean(parts[6].trim()));
                
                System.out.println("\nTicket ID: " + ticket.getTicketId());
                System.out.println("Spot: " + ticket.getSpotId());
                System.out.println("Entry Time: " + ticket.getEntryTime().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                System.out.println("Status: " + (ticket.isPaid() ? "Paid" : "Active"));
                if (ticket.isPaid()) {
                    System.out.println("Amount Paid: $" + String.format("%.2f", ticket.getAmountPaid()));
                }
            }
        }
        
        if (!found) {
            System.out.println("No tickets found for your vehicle.");
        }
    }
}