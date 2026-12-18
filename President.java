
public class President extends Member {

    public President(int memberId, String name, String email) {
        super(memberId, name, email);
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public String getResponsibility() {
        return "Leads the club and manages all activities.";
    }

    public void approveEvents() {
        System.out.println("President can approve club events.");
    }
}
