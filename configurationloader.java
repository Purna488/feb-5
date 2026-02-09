public class configurationloader {
    public static void main(String[] args) {

        
        int maxUsers = 120;
        double threshold = 100.0;
        boolean featureEnabled = true;
        String environment = "PRODUCTION";

        System.out.println("Environment: " + environment);
        System.out.println("Max Users: " + maxUsers);
        System.out.println("Threshold: " + threshold);
        System.out.println("Feature Enabled: " + featureEnabled);
        if (maxUsers > threshold) {
            System.out.println("\nWARNING: Max users exceed the defined threshold!");
        } else {
            System.out.println("\nSystem limits are within safe threshold.");
        }
    }
}

