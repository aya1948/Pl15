package models;

public class ExitOperator extends User {
    public ExitOperator(String username, String password) {
        super(username, password, "EXIT_OPERATOR");
    }
    
    @Override
    public void showMenu() {
        System.out.println("\n=== Exit Operator Dashboard ===");
        System.out.println("1. Calculate Parking Hours");
        System.out.println("2. Process Payment");
        System.out.println("3. View Recent Tickets");
        System.out.println("4. Logout");
    }
}