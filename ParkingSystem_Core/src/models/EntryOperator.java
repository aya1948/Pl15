package models;

public class EntryOperator extends User {
    public EntryOperator(String username, String password) {
        super(username, password, "ENTRY_OPERATOR");
    }
    
    @Override
    public void showMenu() {
        System.out.println("\n=== Entry Operator Dashboard ===");
        System.out.println("1. View Available Spots");
        System.out.println("2. Advise Free Spot");
        System.out.println("3. View All Spots");
        System.out.println("4. Logout");
    }
}