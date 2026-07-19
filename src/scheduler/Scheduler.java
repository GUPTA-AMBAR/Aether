package scheduler;

import enums.JobPriority;
import job.EmailJob;
import job.ImageJob;
import job.NotificationJob;
import job.PdfJob;
import manager.JobManager;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Scheduler {

    private final ScheduledExecutorService scheduler;
    private final JobManager jobManager;

    private int counter = 1;

    public Scheduler(JobManager jobManager) {

        this.jobManager = jobManager;
        this.scheduler = Executors.newScheduledThreadPool(1);

    }

    public void start() {

        scheduler.scheduleAtFixedRate(() -> {

            switch (counter % 4) {

                case 0:

                    jobManager.submitJob(
                            new EmailJob(
                                    "JOB-" + counter,
                                    "Welcome Email",
                                    JobPriority.HIGH));

                    break;

                case 1:

                    jobManager.submitJob(
                            new PdfJob(
                                    "JOB-" + counter,
                                    "Generate Report",
                                    JobPriority.MEDIUM));

                    break;

                case 2:

                    jobManager.submitJob(
                            new ImageJob(
                                    "JOB-" + counter,
                                    "Resize Image",
                                    JobPriority.LOW));

                    break;

                default:

                    jobManager.submitJob(
                            new NotificationJob(
                                    "JOB-" + counter,
                                    "Push Notification",
                                    JobPriority.HIGH));

            }

            counter++;

        }, 0, 5, TimeUnit.SECONDS);

    }

    public void stop() {

        scheduler.shutdown();

        System.out.println();

        System.out.println("Scheduler stopped.");

    }

}