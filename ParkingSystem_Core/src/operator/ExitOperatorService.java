package operator;

import models.Ticket;
import utils.*;
import java.util.List;

public class ExitOperatorService {
    
    public void calculateParkingHours() {
        System.out.println("\n=== Calculate Parking Hours ===");
        
        String ticketId = utils.Validator.getStringInput("Enter Ticket ID: ");
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        Ticket ticket = null;
        
        for (String line : ticketLines) {
            String[] parts = line.split(",");
            if (parts.length >= 7 && parts[0].trim().equals(ticketId)) {
                ticket = new Ticket(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                                  parts[3].trim(), parts[4].trim(), 
                                  Double.parseDouble(parts[5].trim()),
                                  Boolean.parseBoolean(parts[6].trim()));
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
        
        long hours = ticket.getParkedHours();
        if (hours < 1) hours = 1;
        double amountDue = hours * Constants.HOURLY_RATE;
        
        System.out.println("\n=== PARKING CALCULATION ===");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle: " + ticket.getVehiclePlate());
        System.out.println("Spot: " + ticket.getSpotId());
        System.out.println("Entry Time: " + ticket.getEntryTime());
        System.out.println("Current Time: " + java.time.LocalDateTime.now());
        System.out.println("Hours Parked: " + hours);
        System.out.println("Hourly Rate: $" + Constants.HOURLY_RATE);
        System.out.println("Amount Due: $" + String.format("%.2f", amountDue));
        System.out.println("\nPlease collect payment from customer.");
    }
    
    public void processPayment() {
        System.out.println("\n=== Process Payment ===");
        
        String ticketId = utils.Validator.getStringInput("Enter Ticket ID: ");
        
        customer.CustomerService customerService = new customer.CustomerService();
        customerService.payForParking(ticketId);
    }
    
    public void viewRecentTickets() {
        System.out.println("\n=== Recent Tickets (Last 10) ===");
        
        List<String> ticketLines = FileUtil.readAllLines(Constants.TICKETS_FILE);
        int count = 0;
        int maxToShow = Math.min(10, ticketLines.size());
        
        for (int i = Math.max(0, ticketLines.size() - 10); i < ticketLines.size(); i++) {
            String[] parts = ticketLines.get(i).split(",");
            if (parts.length >= 7) {
                Ticket ticket = new Ticket(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                                         parts[3].trim(), parts[4].trim(),
                                         Double.parseDouble(parts[5].trim()),
                                         Boolean.parseBoolean(parts[6].trim()));
                
                System.out.println("\nTicket ID: " + ticket.getTicketId());
                System.out.println("Vehicle: " + ticket.getVehiclePlate());
                System.out.println("Spot: " + ticket.getSpotId());
                System.out.println("Entry Time: " + ticket.getEntryTime());
                System.out.println("Status: " + (ticket.isPaid() ? "Paid" : "Active"));
                if (ticket.isPaid()) {
                    System.out.println("Amount: $" + String.format("%.2f", ticket.getAmountPaid()));
                }
                count++;
            }
        }
        
        if (count == 0) {
            System.out.println("No tickets found.");
        }
    }
}