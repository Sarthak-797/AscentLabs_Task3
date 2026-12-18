
public class CampusClubManager {

    public static void main(String[] args) {

        
        Member[] members = {
            new President(101, "Rahul", "rahul@gmail.com"),
            new Treasurer(102, "Prince", "prince@gmail.com"),
            new Volunteer(103, "Aman", "aman@gmail.com"),
            new Volunteer(104, "Yash", "yash@gmail.com")
        };

        System.out.println("===== CAMPUS CLUB MANAGER =====");

        
        for (Member member : members) {

            System.out.println("\n----------------------------");
            member.displayDetails();
        }
        System.out.println("");
        System.out.println("===== CLUB SUMMARY =====");
        System.out.println("Total Club Members: " + members.length);
    }
}
