public class BatchJobProcessor {
    public static void main(String[] args) {

        // Sample batch records
        int[] records = {100, 200, -1, 300, 999, 400, 500};

        System.out.println("Starting batch job...\n");

        // Process records
        for (int i = 0; i < records.length; i++) {

            // Critical error condition
            if (records[i] == 999) {
                System.out.println("CRITICAL ERROR at record " + (i + 1));
                System.out.println("Stopping batch job!");
                break;
            }

            // Invalid record condition
            if (records[i] < 0) {
                System.out.println("Skipping invalid record at position " + (i + 1));
                continue;
            }

            // Process valid record
            System.out.println("Processing record " + (i + 1) +
                               " with value: " + records[i]);
        }

        System.out.println("\nBatch job ended.");
    }
}

