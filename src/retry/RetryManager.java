package retry;

import exception.JobExecutionException;
import job.Job;

public class RetryManager {

    private final int maxRetries;
    private final long initialDelay;
    private final double backoffMultiplier;

    public RetryManager(int maxRetries,
                        long initialDelay,
                        double backoffMultiplier) {

        this.maxRetries = maxRetries;
        this.initialDelay = initialDelay;
        this.backoffMultiplier = backoffMultiplier;
    }

    public boolean executeWithRetry(Job job) {

        long currentDelay = initialDelay;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {

            try {

                System.out.println("\n========================================");
                System.out.println("Attempt      : " + attempt);
                System.out.println("Job ID       : " + job.getJobId());
                System.out.println("Job Name     : " + job.getJobName());
                System.out.println("Priority     : " + job.getPriority());

                job.execute();

                System.out.println("Status       : SUCCESS");
                System.out.println("========================================");

                return true;

            } catch (JobExecutionException e) {

                System.out.println("Status       : FAILED");
                System.out.println("Reason       : " + e.getMessage());

                if (attempt == maxRetries) {

                    System.out.println("Maximum retry attempts reached.");
                    System.out.println("========================================");

                    return false;
                }

                System.out.println("Waiting " + currentDelay + " ms before retry...");

                try {

                    Thread.sleep(currentDelay);

                } catch (InterruptedException ex) {

                    Thread.currentThread().interrupt();

                    System.out.println("Retry interrupted.");

                    return false;
                }

                currentDelay = (long) (currentDelay * backoffMultiplier);
            }
        }

        return false;
    }
}