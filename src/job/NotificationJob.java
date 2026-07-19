package job;

import enums.JobPriority;
import exception.JobExecutionException;

public class NotificationJob extends AbstractJob {

    public NotificationJob(String jobId, String jobName, JobPriority priority) {
        super(jobId, jobName, priority);
    }

    @Override
    public void execute() throws JobExecutionException {

        System.out.println("Sending Notification : " + getJobName());

    }

}