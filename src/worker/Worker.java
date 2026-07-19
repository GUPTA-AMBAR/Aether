package worker;

import enums.JobStatus;
import job.Job;
import manager.JobManager;
import metrics.Metrics;
import queue.JobQueue;
import retry.RetryManager;

public class Worker implements Runnable {

    private final String workerName;
    private final JobQueue jobQueue;
    private final Metrics metrics;
    private final RetryManager retryManager;
    private final JobManager jobManager;

    public Worker(String workerName,
                  JobQueue jobQueue,
                  Metrics metrics,
                  RetryManager retryManager,
                  JobManager jobManager) {

        this.workerName = workerName;
        this.jobQueue = jobQueue;
        this.metrics = metrics;
        this.retryManager = retryManager;
        this.jobManager = jobManager;
    }

    @Override
    public void run() {

        System.out.println(workerName + " started.");

        while (!Thread.currentThread().isInterrupted()) {

            try {

                // Wait until a job is available
                Job job = jobQueue.takeJob();

                System.out.println();
                System.out.println(workerName +
                        " picked Job : " + job.getJobId());

                // Update Job Status
                jobManager.updateJobStatus(
                        job.getJobId(),
                        JobStatus.RUNNING);

                // Update Metrics
                metrics.incrementRunningJobs();

                // Execute Job with Retry
                boolean success =
                        retryManager.executeWithRetry(job);

                // Running finished
                metrics.decrementRunningJobs();

                if (success) {

                    jobManager.updateJobStatus(
                            job.getJobId(),
                            JobStatus.COMPLETED);

                    metrics.incrementCompletedJobs();

                    System.out.println(
                            workerName +
                                    " completed Job : "
                                    + job.getJobId());

                } else {

                    jobManager.updateJobStatus(
                            job.getJobId(),
                            JobStatus.FAILED);

                    metrics.incrementFailedJobs();

                    System.out.println(
                            workerName +
                                    " failed Job : "
                                    + job.getJobId());

                }

            }

            catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        workerName +
                                " interrupted.");

                break;
            }

        }

        System.out.println(workerName + " stopped.");

    }

}