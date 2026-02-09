public class AccessPermissionValidator {
    public static void main(String[] args) {

        
        int age = 20;
        boolean hasValidId = true;
        boolean hasActiveSubscription = false;

        
        if (age >= 18 && hasValidId && hasActiveSubscription) {
            System.out.println("ACCESS GRANTED");
        } else {
            System.out.println("ACCESS DENIED");

            
            if (age < 18) {
                System.out.println("Reason: User is under 18");
            }
            if (!hasValidId) {
                System.out.println("Reason: Invalid ID");
            }
            if (!hasActiveSubscription) {
                System.out.println("Reason: Subscription inactive");
            }
        }
    }
}

