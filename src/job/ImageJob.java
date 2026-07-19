package job;

import enums.JobPriority;
import exception.JobExecutionException;

public class ImageJob extends AbstractJob {

    public ImageJob(String jobId, String jobName, JobPriority priority) {
        super(jobId, jobName, priority);
    }

    @Override
    public void execute() throws JobExecutionException {

        System.out.println("Processing Image : " + getJobName());

    }

}