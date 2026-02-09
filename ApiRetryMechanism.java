public class ApiRetryMechanism {

    public static void main(String[] args) {

        int maxRetries = 3;
        int attempt = 1;
        boolean success = false;

        System.out.println("Starting API call...");

        // Retry loop
        while (attempt <= maxRetries) {

            System.out.println("Attempt " + attempt);

            // Simulated API call
            success = simulateApiCall();

            if (success) {
                System.out.println("API call successful!");
                break; // exit early on success
            } else {
                System.out.println("API call failed.");
            }

            attempt++;
        }

        // Final status
        if (!success) {
            System.out.println("API failed after " + maxRetries + " attempts.");
        }
    }

    // Mock API call method
    static boolean simulateApiCall() {
        // Simulate success on 2nd attempt
        return Math.random() > 0.5;
    }
}

