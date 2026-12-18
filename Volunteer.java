
public class Volunteer extends Member {

    public Volunteer(int memberId, String name, String email) {
        super(memberId, name, email);
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public String getResponsibility() {
        return "Helps organize events and supports club activities.";
    }

    public void assistEvents() {
        System.out.println("Volunteer can assist in club events.");
    }
}
