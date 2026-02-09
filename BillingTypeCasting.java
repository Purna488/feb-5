public class BillingTypeCasting {
    public static void main(String[] args) {

    
        double billAmount = 1234.75;

        
        int storedAmount = (int) billAmount;

        
        double convertedBack = storedAmount;

    
        System.out.println("Original Bill Amount (double): " + billAmount);
        System.out.println("Stored Amount (int): " + storedAmount);
        System.out.println("Converted Back (implicit cast to double): " + convertedBack);

        
        double precisionLoss = billAmount - storedAmount;
        System.out.println("Precision Loss: " + precisionLoss);
    }
}
    