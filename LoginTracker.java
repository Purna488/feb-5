class UserSession {

    
    static int totalLogins = 0;

    
    int sessionId;

    
    UserSession(int sessionId) {
        this.sessionId = sessionId;
        totalLogins++;
        System.out.println("User logged in with Session ID: " + sessionId);
        System.out.println("Total logins so far: " + totalLogins);
        System.out.println("---------------------------");
    }
}

public class LoginTracker {
    public static void main(String[] args) {

        UserSession user1 = new UserSession(101);
        UserSession user2 = new UserSession(102);
        UserSession user3 = new UserSession(103);
    }
}
