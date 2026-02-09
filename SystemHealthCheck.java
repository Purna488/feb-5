public class SystemHealthCheck {
    public static void main(String[] args) {

        // System resource values
        double totalCpu = 100.0;      // total CPU capacity
        double usedCpu = 72.5;        // used CPU

        double totalMemory = 16000;   // in MB
        double usedMemory = 13000;    // in MB

        // Calculate usage percentages (arithmetic operators)
        double cpuUsagePercent = (usedCpu / totalCpu) * 100;
        double memoryUsagePercent = (usedMemory / totalMemory) * 100;

        // Display usage
        System.out.println("CPU Usage: " + cpuUsagePercent + "%");
        System.out.println("Memory Usage: " + memoryUsagePercent + "%");

        // Health check using ternary operator
        String systemHealth =
                (cpuUsagePercent < 80 && memoryUsagePercent < 80)
                ? "HEALTHY"
                : "CRITICAL";

        System.out.println("System Health Status: " + systemHealth);
    }
}


        

