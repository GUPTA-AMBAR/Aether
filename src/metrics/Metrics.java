package metrics;

import java.util.concurrent.atomic.AtomicInteger;

public class Metrics {

    private final AtomicInteger submittedJobs;
    private final AtomicInteger runningJobs;
    private final AtomicInteger completedJobs;
    private final AtomicInteger failedJobs;

    public Metrics() {

        submittedJobs = new AtomicInteger(0);
        runningJobs = new AtomicInteger(0);
        completedJobs = new AtomicInteger(0);
        failedJobs = new AtomicInteger(0);

    }

    // Increment Methods

    public void incrementSubmittedJobs() {
        submittedJobs.incrementAndGet();
    }

    public void incrementRunningJobs() {
        runningJobs.incrementAndGet();
    }

    public void incrementCompletedJobs() {
        completedJobs.incrementAndGet();
    }

    public void incrementFailedJobs() {
        failedJobs.incrementAndGet();
    }

    // Decrement Running Jobs

    public void decrementRunningJobs() {
        runningJobs.decrementAndGet();
    }

    // Getter Methods

    public int getSubmittedJobs() {
        return submittedJobs.get();
    }

    public int getRunningJobs() {
        return runningJobs.get();
    }

    public int getCompletedJobs() {
        return completedJobs.get();
    }

    public int getFailedJobs() {
        return failedJobs.get();
    }

    // Display Metrics

    public void printMetrics() {

        System.out.println();
        System.out.println("========== AETHER METRICS ==========");
        System.out.println("Submitted Jobs : " + getSubmittedJobs());
        System.out.println("Running Jobs   : " + getRunningJobs());
        System.out.println("Completed Jobs : " + getCompletedJobs());
        System.out.println("Failed Jobs    : " + getFailedJobs());
        System.out.println("====================================");
        System.out.println();

    }

}