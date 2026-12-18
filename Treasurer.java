
public class Treasurer extends Member {

    public Treasurer(int memberId, String name, String email) {
        super(memberId, name, email);
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public String getResponsibility() {
        return "Manages club funds, budgets, and expenses.";
    }

    public void manageFunds() {
        System.out.println("Treasurer can manage club funds.");
    }
}
