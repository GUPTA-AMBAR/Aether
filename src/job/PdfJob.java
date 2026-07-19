package job;

import enums.JobPriority;
import exception.JobExecutionException;

public class PdfJob extends AbstractJob {

    public PdfJob(String jobId, String jobName, JobPriority priority) {
        super(jobId, jobName, priority);
    }

    @Override
    public void execute() throws JobExecutionException {

        System.out.println("Generating PDF : " + getJobName());

    }

}