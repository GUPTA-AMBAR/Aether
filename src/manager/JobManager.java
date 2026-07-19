package manager;

import enums.JobStatus;
import job.Job;
import metrics.Metrics;
import queue.JobQueue;
import retry.RetryManager;
import worker.Worker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JobManager {

    private final JobQueue jobQueue;
    private final Metrics metrics;
    private final RetryManager retryManager;

    private final ExecutorService executorService;

    private final ConcurrentHashMap<String, Job> jobs;

    private final int workerCount;

    public JobManager(int workerCount,
                      RetryManager retryManager) {

        this.workerCount = workerCount;

        this.retryManager = retryManager;

        this.jobQueue = new JobQueue();

        this.metrics = new Metrics();

        this.jobs = new ConcurrentHashMap<>();

        this.executorService =
                Executors.newFixedThreadPool(workerCount);

        startWorkers();

    }

    /**
     * Start all worker threads.
     */
    private void startWorkers() {

        for (int i = 1; i <= workerCount; i++) {

            Worker worker = new Worker(
                    "Worker-" + i,
                    jobQueue,
                    metrics,
                    retryManager,
                    this
            );

            executorService.submit(worker);

        }

    }

    /**
     * Submit a new job.
     */
    public void submitJob(Job job) {

        try {

            jobs.put(job.getJobId(), job);

            job.setStatus(JobStatus.QUEUED);

            jobQueue.submitJob(job);

            metrics.incrementSubmittedJobs();

            System.out.println(
                    "Job Submitted : "
                            + job.getJobId());

        }

        catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Failed to submit job.");

        }

    }

    /**
     * Update job status.
     */
    public void updateJobStatus(String jobId,
                                JobStatus status) {

        Job job = jobs.get(jobId);

        if (job != null) {

            job.setStatus(status);

        }

    }

    /**
     * Get a job by id.
     */
    public Job getJob(String jobId) {

        return jobs.get(jobId);

    }

    /**
     * Get all jobs.
     */
    public Map<String, Job> getAllJobs() {

        return jobs;

    }

    /**
     * Print all jobs.
     */
    public void printAllJobs() {

        System.out.println();

        System.out.println("========== JOB STATUS ==========");

        for (Job job : jobs.values()) {

            System.out.println(
                    job.getJobId()
                            + " | "
                            + job.getJobName()
                            + " | "
                            + job.getPriority()
                            + " | "
                            + job.getStatus()
            );

        }

        System.out.println("===============================");

    }

    /**
     * Print project metrics.
     */
    public void printMetrics() {

        metrics.printMetrics();

    }

    /**
     * Gracefully stop all workers.
     */
    public void shutdown() {

        System.out.println();

        System.out.println("Stopping Job Manager...");

        executorService.shutdownNow();

        System.out.println("Executor Service Shutdown.");

    }

}